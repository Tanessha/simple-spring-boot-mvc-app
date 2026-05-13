package com.example.simplemvc.controller;

import com.example.simplemvc.model.Task;
import com.example.simplemvc.model.TaskStatus;
import com.example.simplemvc.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.findAll());
        return "tasks/list";
    }

    @GetMapping("/tasks/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("pageTitle", "Add Task");
        model.addAttribute("formAction", "/tasks");
        return "tasks/form";
    }

    @PostMapping("/tasks")
    public String createTask(@Valid @ModelAttribute("task") Task task,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("pageTitle", "Add Task");
            model.addAttribute("formAction", "/tasks");
            return "tasks/form";
        }

        taskService.create(task);
        redirectAttributes.addFlashAttribute("message", "Task added successfully.");
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/{id}")
    public String viewTask(@PathVariable Long id, Model model) {
        Task task = taskService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
        model.addAttribute("task", task);
        return "tasks/detail";
    }

    @GetMapping("/tasks/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Task task = taskService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
        model.addAttribute("task", task);
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("pageTitle", "Edit Task");
        model.addAttribute("formAction", "/tasks/" + id + "/edit");
        return "tasks/form";
    }

    @PostMapping("/tasks/{id}/edit")
    public String updateTask(@PathVariable Long id,
                             @Valid @ModelAttribute("task") Task task,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("pageTitle", "Edit Task");
            model.addAttribute("formAction", "/tasks/" + id + "/edit");
            return "tasks/form";
        }

        taskService.update(id, task)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
        redirectAttributes.addFlashAttribute("message", "Task updated successfully.");
        return "redirect:/tasks/" + id;
    }

    @PostMapping("/tasks/{id}/complete")
    public String completeTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (taskService.markCompleted(id)) {
            redirectAttributes.addFlashAttribute("message", "Task marked as completed.");
        }
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (taskService.delete(id)) {
            redirectAttributes.addFlashAttribute("message", "Task deleted successfully.");
        }
        return "redirect:/tasks";
    }
}
