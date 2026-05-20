package com.kuleshov.airport.parser;

import com.kuleshov.airport.entity.Airplane;
import com.kuleshov.airport.exception.AirportException;
import com.kuleshov.airport.state.ArrivedState;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AirportParser {
    private static final Logger logger = LogManager.getLogger(AirportParser.class);
    private static final String REGEX_DELIMITER = "\\s+";


    public int[] parseAirportConfig(String configLine) throws AirportException {
        try {
            String[] parts = configLine.trim().split(REGEX_DELIMITER);
            int gateCount = Integer.parseInt(parts[0]);
            int terminalCapacity = Integer.parseInt(parts[1]);

            return new int[]{gateCount, terminalCapacity};
        } catch (Exception e) {
            logger.error("Error of parsing: {}", configLine, e);
            throw new AirportException("Unreadable", e);
        }
    }

    public List<Airplane> parseAirplanes(List<String> lines) throws AirportException {
        List<Airplane> airplanes = new ArrayList<>();

        try {
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i).trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(REGEX_DELIMITER);
                String airplaneId = parts[0];
                int maxCapacity = Integer.parseInt(parts[1]);
                int passengerCount = Integer.parseInt(parts[2]);

                Airplane airplane = new Airplane(airplaneId, maxCapacity, passengerCount, new ArrivedState());
                airplanes.add(airplane);
            }

            logger.info("Done: {}", airplanes.size());
            return airplanes;

        } catch (Exception e) {
            logger.error("Error", e);
            throw new AirportException("Unreadable", e);
        }
    }
}