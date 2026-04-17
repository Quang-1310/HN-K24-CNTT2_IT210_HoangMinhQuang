package org.example.ptit_cntt2_it210_session10.model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class TaskItem {
    private String id;

    @NotBlank(message = "Tên công việc không được để trống")
    @Min(value = 5, message = "Độ dài tối thiểu 5 ký tự")
    private String title;

    @NotBlank(message = "Hạn hoàn thành không được để trống")
    @Future(message = "Hạn hoàn thành phải là ngày trong tương lai")
    private LocalDate deadline;


    private Prioriry prioriry;

    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate deadline, Prioriry prioriry) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.prioriry = prioriry;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Prioriry getPrioriry() {
        return prioriry;
    }

    public void setPrioriry(Prioriry prioriry) {
        this.prioriry = prioriry;
    }
}
