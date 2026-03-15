package com.example.taskmanagerapi;

import com.example.taskmanagerapi.entity.Task;
import com.example.taskmanagerapi.entity.User;
import com.example.taskmanagerapi.enums.TaskStatus;
import com.example.taskmanagerapi.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.awt.*;

import static org.assertj.core.api.Assertions.assertThat;



@SpringBootTest
public class TaskTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    public void testTaskCreation() {
        Task task = new Task();
        User owner = new User();
        owner.setId(1L);
        owner.setUsername("testuser");

        task.setTitle("Тестовая задача");
        task.setDescription("Описание");
        task.setOwner(owner);
        task.setStatus(TaskStatus.TODO);
        Task savedTask = taskRepository.save(task);


        assertThat(savedTask.getTitle()).isEqualTo("Тестовая задача");
        assertThat(savedTask.getOwner()).isEqualTo(owner);
        assertThat(savedTask.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(savedTask.getCreatedAt()).isNotNull();
    }

}
