package edu.kantseryk.security25.task;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/*
  @author Alona
  @project security25
  @class TaskRestController
  @version 1.0.0
  @since 20.09.2025 - 19.21
*/
@RestController
@RequestMapping("/api/v1/tasks")
@AllArgsConstructor
public class TaskRestController {
    private final TaskService service;

    @GetMapping
    public List<Task> getItems() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Task getOneItem(@PathVariable String id) {
        return service.getById(id);
    }

        @DeleteMapping ("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return service.create(task);
    }

    @PutMapping
    public Task update(@RequestBody Task task) {
        return service.update(task);
    }

    @GetMapping("/search/completed/{flag}")
    public List<Task> byCompleted(@PathVariable boolean flag) {
        return service.findByCompleted(flag);
    }

    @PatchMapping("/{id}/completed/{value}")
    public Task setCompleted(@PathVariable String id, @PathVariable boolean value) {
        return service.markCompleted(id, value);
    }

    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello User!";
    }

    @GetMapping("/hello/admin")
    public String helloAdmin() {
        return "Hello Admin!";
    }

    @GetMapping("/hello/unknown")
    public String helloUnknown() {
        return "Hello Unknown!";
    }





}
