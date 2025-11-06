package com.pashynski.to_do_app.domain.app.converter;

import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToStatusConverter implements Converter<String, TaskStatus> {

    @Override
    public TaskStatus convert(String source) {
        return switch (source) {
            case "Not started" -> TaskStatus.not_started;
            case "In progress" -> TaskStatus.in_progress;
            case "Blocked" -> TaskStatus.blocked;
            case "Completed" -> TaskStatus.completed;
            case "Archived" -> TaskStatus.archived;
            default -> throw new IllegalArgumentException("Unexpected value: " + source);
        };
    }
}