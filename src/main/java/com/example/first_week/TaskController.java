package com.example.first_week;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public Result<List<Task>> list() {
        return Result.ok(taskService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Task> get(@PathVariable Long id) {
        return Result.ok(taskService.getById(id));
    }

    @PostMapping
    public Result<String> create(@Valid @RequestBody Task task) {
        taskService.create(task);
        return Result.ok("创建成功");
    }

    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Long id, @Valid @RequestBody Task task) {
        task.setId(id);                    // 用路径里的 id，不信 body 里的
        taskService.update(task);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        taskService.delete(id);
        return Result.ok("删除成功");
    }

    @GetMapping("/page")
    public Result<Page<Task>> page(
        @RequestParam(defaultValue = "1") int pageNum,
        @RequestParam(defaultValue = "10") int pageSize,
        @RequestParam(required = false) Integer status,
        @RequestParam(required = false) Integer priority,
        @RequestParam(required = false) String keyword) 
    {
        return Result.ok(taskService.page(pageNum, pageSize, status, priority, keyword));
    }

    @GetMapping("/whoami")
    public Result<String> whoami(@RequestAttribute("username") String username) {
        return Result.ok("当前登录用户：" + username);
    }
}
