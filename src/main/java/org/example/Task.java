package org.example;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;


@Data
public class Task {
    private String title;
    private String description;
    private LocalDate dueDate;
    private long daysLeftBeforeDue;

    Task(String title, String description, LocalDate dueDate) {
        this.title =  title;
        this .description = description;
        this.dueDate = dueDate;
    }
    @Override
    public String toString(){
        return "Title: " + this.title +"\n" +
                "Description: "+this.description + "\n" +
                "Due date: " +this.dueDate + "\n" + "\n";
    }


}
