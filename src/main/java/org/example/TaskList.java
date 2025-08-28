package org.example;

import lombok.Data;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskList {
    List<Task> taskList = new ArrayList<>();


    public void addTask(Task t) {
        this.taskList.add(t);
    }

    public List<Task> filterList(String wordToFilter) {
        return taskList.stream()
                .filter(x -> x.getDescription().toLowerCase().contains(wordToFilter.toLowerCase())
                        || x.getTitle().toLowerCase().contains(wordToFilter.toLowerCase()))
                .toList();
    }

    public List<Task> sortListByDueDate() {
        return taskList.stream().sorted(Comparator.comparing(Task::getDueDate)).toList();
    }

    public List<Task> dueToday() {
      return  taskList.stream()
                .filter(x -> x.getDueDate().equals(LocalDate.now())).toList();

    }
    public List<Task> tasksOverDueDate(){
        return  taskList.stream()
                .filter(x -> x.getDueDate().isBefore(LocalDate.now())).toList();

    }
    public List<Task> getTaskList() {
        return this.taskList;
    }

    public void sortByCategory(){

        List<Task>gardenTask = taskList.stream().filter(x -> x.getClass() == GardenTask.class).toList();
        System.out.println("Garden tasks" + "\n" + gardenTask);

        List<Task>otherTasks = taskList.stream().filter(x -> x.getClass() != GardenTask.class).toList();
        System.out.println("Other tasks" + "\n" + otherTasks);
 }

    public void daysLeftBeforeDue() {
        LocalDate today = LocalDate.now();

        taskList.stream().forEach(task -> {
            LocalDate dueDate = task.getDueDate();
            task.setDaysLeftBeforeDue(Period.between(today,dueDate).getDays());

        });
        List <Task> sortedByDueDate = taskList.stream().sorted(Comparator.comparing(Task::getDaysLeftBeforeDue)).toList();
        sortedByDueDate.forEach(task -> {
            if (task.getDaysLeftBeforeDue() >= 0) {
                System.out.println("Task: " + task.getTitle() + " - Days left: " + task.getDaysLeftBeforeDue());
            } else {
                System.out.println("Task: " + task.getTitle() + " - Overdue by " + Math.abs(task.getDaysLeftBeforeDue()) + " days");
            }

        });
    }


}
