package edu.kantseryk.security25.task;

import lombok.*;
import org.springframework.data.annotation.Id;

/*
  @author Alona
  @project security25
  @class Task
  @version 1.0.0
  @since 20.09.2025 - 19.07
*/
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Task {

    @Id
    private String id;
    private String title;
    private String details;
    private boolean completed;

    public Task(String name, String description) {
        this.title = name;
        this.details = description;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Task task)) return false;

        return getId().equals(task.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}
