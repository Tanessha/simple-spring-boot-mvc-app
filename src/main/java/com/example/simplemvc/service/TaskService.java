package com.example.simplemvc.service;

import com.example.simplemvc.model.Task;
import com.example.simplemvc.model.TaskStatus;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final Map<Long, Task> tasks = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @PostConstruct
    void loadSampleTasks() {
        create(new Task(null, "Submit Spring Boot MVC assignment",
                "Build a small app with controller, service, model, and Thymeleaf views.",
                TaskStatus.IN_PROGRESS, LocalDate.now().plusDays(2)));
        create(new Task(null, "Revise MVC notes",
                "Review request mapping, model attributes, and form binding.",
                TaskStatus.PENDING, LocalDate.now().plusDays(5)));
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task create(Task task) {
        long id = nextId.getAndIncrement();
        task.setId(id);
        tasks.put(id, task);
        return task;
    }

    public Optional<Task> update(Long id, Task updatedTask) {
        if (!tasks.containsKey(id)) {
            return Optional.empty();
        }

        updatedTask.setId(id);
        tasks.put(id, updatedTask);
        return Optional.of(updatedTask);
    }

    public boolean markCompleted(Long id) {
        Task task = tasks.get(id);
        if (task == null) {
            return false;
        }

        task.setStatus(TaskStatus.COMPLETED);
        return true;
    }

    public boolean delete(Long id) {
        return tasks.remove(id) != null;
    }
}
