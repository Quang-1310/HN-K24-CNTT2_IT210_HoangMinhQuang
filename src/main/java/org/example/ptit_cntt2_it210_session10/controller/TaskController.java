package org.example.ptit_cntt2_it210_session10.controller;

import org.example.ptit_cntt2_it210_session10.model.Prioriry;
import org.example.ptit_cntt2_it210_session10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class TaskController {
    List<TaskItem> taskItems = new ArrayList<>();

    @GetMapping("/tasks")
    public String viewTask(Model model){
        taskItems.add(new TaskItem("Task1", "Tên công việc 1", LocalDate.now(), Prioriry.HIGH));
        taskItems.add(new TaskItem("Task2", "Tên công việc 2", LocalDate.now(), Prioriry.MEDIUM));
        taskItems.add(new TaskItem("Task3", "Tên công việc 3", LocalDate.now(), Prioriry.LOW));

        model.addAttribute("tasks", taskItems);
        return "task-list";
    }

    @GetMapping("/addTask")
    public String formTask(Model model){
        TaskItem task = new TaskItem();

        model.addAttribute("task", task);
        return "task-form";
    }

//    @PostMapping("/addTask")
//    public String addTask(){
//
//    }
}
