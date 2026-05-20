package com.kuleshov.airport.state;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;
import com.kuleshov.airport.service.Airport;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class DisembarkingState implements AirplaneState {
    private static final Logger logger = LogManager.getLogger(DisembarkingState.class);

    @Override
    public void nextStep(Airplane airplane) throws AirportException {
        Airport airport = Airport.getInstance();

        logger.info("Plane {} disemb {} pas.",
                airplane.getAirplaneId(), airplane.getPassengerCount());

        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AirportException("Interrupter", e);
        }

        airport.getAirportLock().lock();
        try {
            int passengersDebarked = airplane.getPassengerCount();
            int currentTerminalPeople = airport.getCurrentTerminalPassengers();


            airport.setCurrentTerminalPassengers(currentTerminalPeople + passengersDebarked);
            airplane.setPassengerCount(0);

            logger.info("Plane {} set. Terminal has : {}/{}",
                    airplane.getAirplaneId(),
                    airport.getCurrentTerminalPassengers(),
                    airport.getTerminalCapacity());

            airplane.setCurrentState(new BoardingState());

        } finally {
            airport.getAirportLock().unlock();
        }
    }
}
