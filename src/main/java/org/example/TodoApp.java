package org.example;

import java.util.ArrayList;
import java.util.List;

public class TodoApp {

    private final List<String> tasks = new ArrayList<>();

    public void addTask(String task) {
        if (task == null || task.isBlank()) {
            throw new IllegalArgumentException("Task cannot be empty");
        }
        tasks.add(task);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public List<String> getTasks() {
        return tasks;
    }

    public static void main(String[] args) {
        TodoApp app = new TodoApp();
        app.addTask("ПЗ2");
        app.addTask("Работа");
        System.out.println("Список задач:");
        for (String t : app.getTasks()) {
            System.out.println(" - " + t);
        }
    }
}