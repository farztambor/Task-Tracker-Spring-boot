package com.farz.tasks.mappers;

import com.farz.tasks.domain.dto.TaskDto;
import com.farz.tasks.domain.dto.TaskListDto;
import com.farz.tasks.domain.entities.TaskList;

public interface TaskListMapper {

   TaskList fromDto(TaskListDto taskListDto);
   TaskListDto toDto(TaskList taskList);
}
