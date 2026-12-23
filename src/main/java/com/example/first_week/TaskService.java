package com.example.first_week;

import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Service
public class TaskService {
    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public List<Task> listAll() {
        return taskMapper.selectList(null);
    }

    public Task getById(Long id) {
        return taskMapper.selectById(id);
    }

    public void create(Task task) {
        taskMapper.insert(task);
    }

    public void update(Task task) {
        taskMapper.updateById(task);
    }

    public void delete(Long id) {
        taskMapper.deleteById(id);
    }

    public Page<Task> page(int pageNum, int pageSize, Integer status, Integer priority, String keyword) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, Task::getStatus, status)
                .eq(priority != null, Task::getPriority, priority)
                .like(keyword != null && !keyword.isEmpty(), Task::getTitle,keyword)
                .orderByDesc(Task::getPriority)
                .orderByDesc(Task::getId);
        return taskMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }
}

