package org.example;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        TaskList taskList = new TaskList();

        //Task 3.1
        taskList.addTask(new Task("Clean Dishes", "Clean dishes in the kitchen", LocalDate.of(2025,11,28)));
        taskList.addTask(new Task("Toilet", "Go clean the bathroom", LocalDate.of(2025,10,20)));
        taskList.addTask(new Task("Eat food", "eat all the food in the kitchen", LocalDate.of(2026,7,2)));
        taskList.addTask(new Task("Moms BirthDay", "write mom <3", LocalDate.of(2025,8,27)));

        //task 4(
        taskList.addTask(new GardenTask("Remove tree","Remove the oak in the garden",LocalDate.of(2025,8,29),"Behind the shed"));
        taskList.addTask(new GardenTask("Smell grass","Only if its raining",LocalDate.of(2025,8,29),"Out on the grass"));
        taskList.addTask(new GardenTask("Remove weed","Its not for smoking! (I swear)",LocalDate.of(2025,8,29),"SecretGarden"));

        //Task 3.2
        //List<Task> filteredList = taskList.filterList("Clean");
        //System.out.println(filteredList);

        //Task 3.3
        //System.out.println(taskList.sortListByDueDate());

        //Task 3.4
        //System.out.println(taskList.dueToday());

        //Task 3.5
        //System.out.println(taskList.tasksOverDueDate());

        //Task 3.6
        //System.out.println(taskList.getTaskList());

        //Task 4.2
//        taskList.sortByCategory();

        taskList.daysLeftBeforeDue();
    }
}