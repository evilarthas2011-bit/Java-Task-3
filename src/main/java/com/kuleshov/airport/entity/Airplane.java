package com.kuleshov.airport.entity;

import com.kuleshov.airport.exception.AirportException;
import com.kuleshov.airport.state.AirplaneState;

import java.util.concurrent.Callable;

public class Airplane implements Callable<Airplane> {

    private final String airplaneId;
    private final int maxCapacity;
    private int passengerCount;

    private AirplaneState currentState;

    private Gate assignedGate;

    public Airplane(String airplaneId, int maxCapacity, int passengerCount, AirplaneState initialState) {
        this.airplaneId = airplaneId;
        this.maxCapacity = maxCapacity;
        this.passengerCount = passengerCount;
        this.currentState = initialState;
    }

    @Override
    public Airplane call() throws AirportException {
        try {
            while (currentState != null) {
                currentState.nextStep(this);
            }
            return this;
        } catch (Exception e) {
            throw new AirportException("Error in cycle " + airplaneId, e);
        } finally {
            if (assignedGate != null) {
                try {
                    assignedGate.unlockGate();
                } catch (IllegalMonitorStateException e) {

                }
            }
        }
    }
    public String getAirplaneId() {

        return airplaneId;
    }
    public int getMaxCapacity() {

        return maxCapacity;
    }

    public int getPassengerCount() {

        return passengerCount;
    }
    public void setPassengerCount(int passengerCount) {

        this.passengerCount = passengerCount;
    }

    public AirplaneState getCurrentState() {

        return currentState;
    }
    public void setCurrentState(AirplaneState currentState) {

        this.currentState = currentState;
    }

    public Gate getAssignedGate() {

        return assignedGate;
    }
    public void setAssignedGate(Gate assignedGate) {

        this.assignedGate = assignedGate;
    }

    @Override
    public String toString() {
        return "Plane " + airplaneId + " (Passengers: " + passengerCount + "/" + maxCapacity + ")";
    }
}
