package com.example.simplemvc.service;

import com.example.simplemvc.model.Task;
import com.example.simplemvc.model.TaskStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class TaskServiceTest {

    @Test
    void createAssignsAnIdAndStoresTask() {
        TaskService service = new TaskService();

        Task saved = service.create(new Task(null, "Test task", "Description",
                TaskStatus.PENDING, LocalDate.now()));

        assertThat(saved.getId()).isNotNull();
        assertThat(service.findById(saved.getId())).contains(saved);
    }

    @Test
    void markCompletedUpdatesStatus() {
        TaskService service = new TaskService();
        Task saved = service.create(new Task(null, "Test task", "Description",
                TaskStatus.PENDING, null));

        boolean updated = service.markCompleted(saved.getId());

        assertThat(updated).isTrue();
        assertThat(service.findById(saved.getId()).orElseThrow().getStatus())
                .isEqualTo(TaskStatus.COMPLETED);
    }
}
