package com.taskmasteria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.taskmasteria.entity.Task;
import com.taskmasteria.entity.Task.Priority;
import com.taskmasteria.entity.Task.Status;
import com.taskmasteria.service.TaskService;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String listTasks(@RequestParam(value = "q", required = false) String query, Model model) {
        model.addAttribute("tasks", taskService.search(query));
        model.addAttribute("query", query);
        addDashboardData(model);
        return "tasks/list";
    }

    @GetMapping("/new")
    public String newTask(Model model) {
        model.addAttribute("task", new Task());
        addFormOptions(model);
        return "tasks/form";
    }

    @PostMapping
    public String saveTask(@ModelAttribute("task") Task task,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        validateTask(task, bindingResult);
        if (bindingResult.hasErrors()) {
            addFormOptions(model);
            return "tasks/form";
        }
        taskService.save(task);
        redirectAttributes.addFlashAttribute("success", "Tarea guardada correctamente");
        return "redirect:/tasks";
    }

    @GetMapping("/{id}")
    public String viewTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.findById(id));
        return "tasks/detail";
    }

    @GetMapping("/{id}/edit")
    public String editTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.findById(id));
        addFormOptions(model);
        return "tasks/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Tarea eliminada correctamente");
        return "redirect:/tasks";
    }

    @GetMapping("/status/{status}")
    public String listByStatus(@PathVariable Status status, Model model) {
        model.addAttribute("tasks", taskService.findByStatus(status));
        model.addAttribute("statusFilter", status);
        addDashboardData(model);
        return "tasks/list";
    }

    @GetMapping("/")
    public String redirectWithSlash() {
        return "redirect:/tasks";
    }

    private void addFormOptions(Model model) {
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("statuses", Status.values());
    }

    private void addDashboardData(Model model) {
        model.addAttribute("totalTasks", taskService.countAll());
        model.addAttribute("pendingTasks", taskService.countByStatus(Status.PENDIENTE));
        model.addAttribute("progressTasks", taskService.countByStatus(Status.EN_PROGRESO));
        model.addAttribute("completedTasks", taskService.countByStatus(Status.COMPLETADA));
    }

    private void validateTask(Task task, BindingResult bindingResult) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            bindingResult.rejectValue("title", "title.required", "El titulo es obligatorio");
        } else if (task.getTitle().length() > 120) {
            bindingResult.rejectValue("title", "title.length", "El titulo no puede superar 120 caracteres");
        }

        if (task.getDescription() != null && task.getDescription().length() > 1000) {
            bindingResult.rejectValue("description", "description.length",
                    "La descripcion no puede superar 1000 caracteres");
        }

        if (task.getPriority() == null) {
            bindingResult.rejectValue("priority", "priority.required", "La prioridad es obligatoria");
        }

        if (task.getStatus() == null) {
            bindingResult.rejectValue("status", "status.required", "El estado es obligatorio");
        }
    }
}
