package com.farz.tasks.mappers;

import com.farz.tasks.domain.dto.TaskDto;
import com.farz.tasks.domain.entities.Task;

public interface TaskMapper {

   Task fromDto(TaskDto taskDto);
   TaskDto todDto(Task task);

}
