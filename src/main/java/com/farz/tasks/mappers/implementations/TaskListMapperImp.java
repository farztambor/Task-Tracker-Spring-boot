package com.farz.tasks.mappers.implementations;

import com.farz.tasks.domain.dto.TaskListDto;
import com.farz.tasks.domain.entities.Task;
import com.farz.tasks.domain.entities.TaskList;
import com.farz.tasks.domain.entities.TaskStatus;
import com.farz.tasks.mappers.TaskListMapper;
import com.farz.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImp implements TaskListMapper {
    private final TaskMapper taskMapper;

    public TaskListMapperImp(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }


    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::fromDto)
                                .toList()
                        ).orElse(null),
                null,
                null

        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream().map(taskMapper::todDto).toList()
                        ).orElse(null)

        );
    }
    private Double calculateTaskListProgress (List<Task> tasks){
        if(null == tasks){
            return null;
        }

        Long closedTaskCount = tasks.stream().filter(task -> TaskStatus.CLOSED  == task.getStatus()
        ).count();

        return (double) closedTaskCount / tasks.size();
    }
}
