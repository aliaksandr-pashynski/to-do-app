package com.pashynski.to_do_app.domain.comment.mapper;

import com.pashynski.to_do_app.domain.comment.dto.CommentDto;
import com.pashynski.to_do_app.domain.comment.dto.CreateCommentDto;
import com.pashynski.to_do_app.domain.comment.entity.CommentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CommentMapper {

    CommentDto toDto(CommentEntity entity);

    CommentEntity toEntity(CreateCommentDto createCommentDto);
}