package com.example.first_week;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@TableName("tasks")
public class Task {
    @TableId(type = IdType.AUTO)
    private Long id;

    @NotBlank(message = "任务标题不能为空")
    @Size(max = 100, message = "标题不能超过100字")
    private String title;

    @Size(max = 500, message = "描述不能超过500字")
    private String description;

    @Min(value = 0, message = "status 只能是 0/1/2")
    @Max(value = 2, message = "status 只能是 0/1/2")
    private Integer status;

    @Min(value = 1, message = "priority 只能是 1/2/3")
    @Max(value = 3, message = "priority 只能是 1/2/3")
    private Integer priority;
    @TableField(fill = FieldFill.INSERT)       // 插入时自动填
    private java.time.LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE) // 插入和更新时自动填
    private java.time.LocalDateTime updatedAt;

    // getter / setter 全部写上
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }
    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.time.LocalDateTime createdAt) { this.createdAt = createdAt; }
    public java.time.LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(java.time.LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
