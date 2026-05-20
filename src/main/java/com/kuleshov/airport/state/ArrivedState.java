package com.kuleshov.airport.state;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.entity.Gate;
import com.kuleshov.airport.exception.AirportException;
import com.kuleshov.airport.service.Airport;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class ArrivedState implements AirplaneState {
    private static final Logger logger = LogManager.getLogger(ArrivedState.class);

    @Override
    public void nextStep(Airplane airplane) throws AirportException {
        Airport airport = Airport.getInstance();

        airport.getAirportLock().lock();
        try {
            Gate freeGate = null;

            while (true) {

                for (Gate gate : airport.getGates()) {
                    if (gate.tryLockGate()) {
                        freeGate = gate;
                        break;
                    }
                }

                boolean hasTerminalSpace = (airport.getCurrentTerminalPassengers() + airplane.getPassengerCount()) <= airport.getTerminalCapacity();

                if (freeGate != null && hasTerminalSpace) {
                    break;
                }

                if (freeGate != null) {
                    freeGate.unlockGate();
                    freeGate = null;
                }

                logger.info("Plane {} awaiit free terminal...", airplane.getAirplaneId());


                try {
                    airport.getCondition().await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new AirportException("Interrupt", e);
                }
            }


            airplane.setAssignedGate(freeGate);
            logger.info("Plane {} successfully take a place {} and prepare to load out passenger.",
                    airplane.getAirplaneId(), freeGate);


            try {
                TimeUnit.MILLISECONDS.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new AirportException("Interrupt", e);
            }


            airplane.setCurrentState(new DisembarkingState());

        } finally {
            airport.getAirportLock().unlock();
        }
    }
}
