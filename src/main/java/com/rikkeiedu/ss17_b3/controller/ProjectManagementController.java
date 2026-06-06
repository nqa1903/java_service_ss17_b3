package com.rikkeiedu.ss17_b3.controller;

import com.rikkeiedu.ss17_b3.service.TaskService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    private final TaskService taskService;

    public ProjectManagementController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Chỉ Product Owner được tạo dự án
     */
    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {
        return "Dự án mới đã được tạo bởi Product Owner.";
    }

    /**
     * Chỉ Scrum Master được quản lý Sprint
     */
    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(@PathVariable UUID id) {
        return "Sprint " + id + " đã được quản lý bởi Scrum Master.";
    }

    /**
     * Chỉ DEV hoặc QA được cập nhật task của chính mình
     */
    @PutMapping("/tasks/{taskId}/status")
    @PreAuthorize(
            "(hasRole('DEV') or hasRole('QA')) " +
                    "and @taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String updateTaskStatus(@PathVariable UUID taskId) {
        return "Trạng thái tác vụ " + taskId + " đã được cập nhật.";
    }

    /**
     * Chỉ người tạo task hoặc PO được xóa task
     */
    @DeleteMapping("/tasks/{taskId}")
    @PreAuthorize(
            "hasRole('PO') " +
                    "or @taskService.isTaskOwner(#taskId, authentication.name)"
    )
    public String deleteTask(@PathVariable UUID taskId) {
        return "Tác vụ " + taskId + " đã được xóa.";
    }
}