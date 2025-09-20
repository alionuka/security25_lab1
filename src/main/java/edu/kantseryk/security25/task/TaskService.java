package edu.kantseryk.security25.task;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/*
  @author Alona
  @project security25
  @class TaskService
  @version 1.0.0
  @since 20.09.2025 - 19.18
*/
@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    private List<Task> tasks;

    @PostConstruct
    void init(){
        tasks.add(new Task("1", "task1", "details1", true));
        tasks.add(new Task("2", "task2", "details2", true));
        tasks.add(new Task("3", "task3", "details3",false));
        repository.saveAll(tasks);
    }

    public List<Task> getAll () {
        return repository.findAll();
    }

    public Task getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Task create(Task task) {
        return repository.save(task);
    }

    public Task update(Task task) {
        return repository.save(task);
    }

    public List<Task> findByCompleted(boolean completed) {
        return repository.findByCompleted(completed);
    }

    public Task markCompleted(String id, boolean value) {
        Task t = getById(id);
        if (t == null) return null;
        t.setCompleted(value);
        return repository.save(t);
    }
}
