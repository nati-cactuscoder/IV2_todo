package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoAppTest {

    @Test
    void addTaskIncreasesCount() {
        TodoApp app = new TodoApp();
        app.addTask("Task 1");
        assertEquals(1, app.getTaskCount());
    }

    @Test
    void addEmptyTaskThrows() {
        TodoApp app = new TodoApp();
        assertThrows(IllegalArgumentException.class, () -> app.addTask("  "));
    }
}