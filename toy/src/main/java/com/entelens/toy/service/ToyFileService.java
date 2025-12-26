package com.entelens.toy.service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.entelens.toy.model.Toy;

/**
 * The main objective of the file-reading logic is to load structured data from an external file,
 *  parse it safely, and transform it into usable in-memory objects without relying on a database.
 */
@Service
public class ToyFileService {

    public List<Toy> readToysFromFile() {
        try {
            var resource = new ClassPathResource("toys.txt");

            try (BufferedReader reader =
                         new BufferedReader(new InputStreamReader(resource.getInputStream()))) {

                return reader.lines()
                        .limit(3) // explicitly read only 3 lines
                        .map(line -> line.split(","))
                        .map(data -> new Toy(
                                Integer.parseInt(data[0]),
                                data[1],
                                Double.parseDouble(data[2])
                        ))
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read toys.txt file", e);
        }
    }
}
