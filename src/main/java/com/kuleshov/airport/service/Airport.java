package com.kuleshov.airport.service;

import com.kuleshov.airport.entity.Gate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Airport {
    private static final Logger logger = LogManager.getLogger(Airport.class);
    private static Airport instance;
    private static final Lock lock = new ReentrantLock();

    private int gateCount;
    private int terminalCapacity;
    private int currentTerminalPassengers;

    private final List<Gate> gates = new ArrayList<>();

    private final Lock airportLock = new ReentrantLock();
    private final Condition condition = airportLock.newCondition();

    private Airport(){

        logger.info("Initialization of Airport");
    }

    public static Airport getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) {
                    instance = new Airport();
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }

    public void initialize(int gateCount, int terminalCapacity) {
        this.gateCount = gateCount;
        this.terminalCapacity = terminalCapacity;
        this.currentTerminalPassengers = 0;

        for (int i = 1; i <= gateCount; i++) {
            gates.add(new Gate(i));
        }
        logger.info("Airport initialization: gates - {}, Terminal Capacity - {}", gateCount, terminalCapacity);
    }
    public int getTerminalCapacity() {
        return terminalCapacity;
    }
    public int getCurrentTerminalPassengers() {
        return currentTerminalPassengers;
    }
    public List<Gate> getGates() {
        return gates;
    }
    public Lock getAirportLock() {
        return airportLock;
    }
    public Condition getCondition() {
        return condition;
    }

    public void setCurrentTerminalPassengers(int currentTerminalPassengers) {
        this.currentTerminalPassengers = currentTerminalPassengers;
    }
}
