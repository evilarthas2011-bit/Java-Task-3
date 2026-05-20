package com.kuleshov.airport.state;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;



import com.kuleshov.airport.service.Airport;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BoardingState implements AirplaneState {
    private static final Logger logger = LogManager.getLogger(BoardingState.class);

    @Override
    public void nextStep(Airplane airplane) throws AirportException {
        Airport airport = Airport.getInstance();

        airport.getAirportLock().lock();
        try {
            int currentTerminalPeople = airport.getCurrentTerminalPassengers();
            int maxToBoard = airplane.getMaxCapacity();
            int actualBoarded = Math.min(currentTerminalPeople, maxToBoard);

            airport.setCurrentTerminalPassengers(currentTerminalPeople - actualBoarded);
            airplane.setPassengerCount(actualBoarded);

            logger.info("Plane {} starts land. Take in {} passengers.",
                    airplane.getAirplaneId(), actualBoarded);

        } finally {
            airport.getAirportLock().unlock();
        }


        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AirportException("Interrupt", e);
        }

        airport.getAirportLock().lock();
        try {
            logger.info("Plane {} served  {}. Fly away!",
                    airplane.getAirplaneId(), airplane.getAssignedGate());

            airplane.getAssignedGate().unlockGate();
            airplane.setAssignedGate(null);


            airport.getCondition().signalAll();


            airplane.setCurrentState(new DepartedState());

        } finally {
            airport.getAirportLock().unlock();
        }
    }
}