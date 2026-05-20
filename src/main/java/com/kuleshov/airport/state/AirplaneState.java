package com.kuleshov.airport.state;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;

public interface AirplaneState {
    void nextStep(Airplane airplane) throws AirportException;
}

