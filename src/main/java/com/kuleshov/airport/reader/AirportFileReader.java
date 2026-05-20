package com.kuleshov.airport.reader;

import com.kuleshov.airport.exception.AirportException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

public class AirportFileReader {
    private static final Logger logger = LogManager.getLogger(AirportFileReader.class);

    public List<String> readLine(String filePath) throws AirportException {
        logger.info("Read a file");
        Path path = Paths.get(filePath);

        try {
            List<String> lines = Files.readAllLines(path);
            logger.info("Read - done, Lines {}", lines.size());
            return lines;
        } catch (IOException e) {
            throw new AirportException("Error of read a file", e);
        }
    }
}

