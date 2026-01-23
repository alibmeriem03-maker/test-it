package com.example.testit.service;
import com.example.testit.repository.UserRepository;
import com.example.testit.service.TaskService;
import com.example.testit.repository.TaskRepository;
import com.example.testit.model.User;
import com.example.testit.model.Task;
import com.example.testit.adapter.mail.MailService;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class TaskServiceTest {

    TaskService taskService;

    TaskRepository taskRepository;

    UserRepository userRepository;
    MailService mailService;
    

    @BeforeEach
    void setUp() {

        
        userRepository = Mockito.mock(UserRepository.class);
        taskService = new TaskService(taskRepository, userRepository, mailService);
}       mailService = Mockito.mock(MailService.class);
        taskRepository = Mockito.mock(TaskRepository.class);
    @Test
    void test1() {

        User user = new User();
        Task task = new Task();
        

    }


   

}
