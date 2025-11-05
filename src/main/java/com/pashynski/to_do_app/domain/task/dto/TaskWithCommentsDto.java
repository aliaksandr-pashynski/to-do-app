package com.pashynski.to_do_app.domain.task.dto;

import com.pashynski.to_do_app.domain.comment.dto.CommentDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class TaskWithCommentsDto extends TaskDto {
    List<CommentDto> comments;
}