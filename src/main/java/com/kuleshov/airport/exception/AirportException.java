package com.kuleshov.airport.exception;

public class AirportException  extends  Exception{
    public AirportException() {

        super();
    }

    public AirportException(String message) {

        super(message);
    }

    public AirportException(String message, Throwable cause) {

        super(message, cause);
    }

    public AirportException(Throwable cause) {

        super(cause);
    }
}
