package edu.kantseryk.security25.task;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
  @author Alona
  @project security25
  @class TaskRepository
  @version 1.0.0
  @since 20.09.2025 - 19.16
*/
@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByCompleted(boolean completed);
}
