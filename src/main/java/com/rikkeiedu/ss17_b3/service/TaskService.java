package com.rikkeiedu.ss17_b3.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("taskService")
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {
        // TODO: Truy vấn DB để kiểm tra owner của task
        return true;
    }

    public String getTaskCreator(UUID taskId) {
        // TODO: Truy vấn DB lấy username người tạo task
        return "creator";
    }
}