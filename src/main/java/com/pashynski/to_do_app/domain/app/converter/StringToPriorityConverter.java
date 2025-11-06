package com.pashynski.to_do_app.domain.app.converter;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToPriorityConverter implements Converter<String, TaskPriority> {

    @Override
    public TaskPriority convert(String source) {
        return switch (source) {
            case "Low" -> TaskPriority.low;
            case "Medium" -> TaskPriority.medium;
            case "High" -> TaskPriority.high;
            case "Critical" -> TaskPriority.critical;
            default -> throw new IllegalArgumentException("Unexpected value: " + source);
        };
    }
}