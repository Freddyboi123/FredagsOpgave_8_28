package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

public class GardenTask extends Task {
    String gardenLocation;

    public GardenTask(String title, String description, LocalDate dueDate, String gardenLocation) {
        super(title,description,dueDate);
        this.gardenLocation = gardenLocation;
    }

}
