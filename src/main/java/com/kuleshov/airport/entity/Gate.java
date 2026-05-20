package com.kuleshov.airport.entity;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Gate {
    private final int gateId;

    private final Lock lock = new ReentrantLock();

    public Gate(int gateId) {

        this.gateId = gateId;
    }

    public int getGateId() {

        return gateId;
    }

    public boolean tryLockGate() {

        return lock.tryLock();
    }

    public void unlockGate() {

        lock.unlock();
    }

    @Override
    public String toString() {

        return "Gate №" + gateId;
    }
}
