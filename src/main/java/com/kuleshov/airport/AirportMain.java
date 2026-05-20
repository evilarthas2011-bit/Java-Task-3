package com.kuleshov.airport;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;
import com.kuleshov.airport.parser.AirportParser;
import com.kuleshov.airport.reader.AirportFileReader;
import com.kuleshov.airport.service.Airport;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AirportMain {
    private static final Logger logger = LogManager.getLogger(AirportMain.class);
    private static final String FILE_PATH = "airport_data.txt";

    public static void main(String[] args) {
        logger.info("Start");

        AirportFileReader reader = new AirportFileReader();
        AirportParser parser = new AirportParser();
        Airport airport = Airport.getInstance();

        try {
            List<String> fileLines = reader.readLine(FILE_PATH);

            if (fileLines.isEmpty()) {
                throw new AirportException("Empty!");
            }

            int[] config = parser.parseAirportConfig(fileLines.get(0));
            int gateCount = config[0];
            int terminalCapacity = config[1];

            airport.initialize(gateCount, terminalCapacity);

            List<Airplane> airplanes = parser.parseAirplanes(fileLines);

            ExecutorService executorService = Executors.newFixedThreadPool(airplanes.size());
            logger.info("Launch ExecutorService...");

            executorService.invokeAll(airplanes);

            logger.info("Successful");

            executorService.shutdown();

        } catch (AirportException e) {
            logger.error("Critical Erorre: ", e);
        } catch (InterruptedException e) {
            logger.error("Interrupt", e);
            Thread.currentThread().interrupt();
        }
    }
}
