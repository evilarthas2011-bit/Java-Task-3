package com.kuleshov.airport.state;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DepartedState implements AirplaneState {
    private static final Logger logger = LogManager.getLogger(DepartedState.class);

    @Override
    public void nextStep(Airplane airplane) throws AirportException {
        logger.info("Plane {} departed.",
                airplane.getAirplaneId());

        airplane.setCurrentState(null);
    }
}