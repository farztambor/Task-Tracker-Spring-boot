package com.farz.tasks.controllers;

import com.farz.tasks.domain.dto.TaskDto;
import com.farz.tasks.domain.entities.Task;
import com.farz.tasks.mappers.TaskMapper;
import com.farz.tasks.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "api/task-lists/{task_list_id}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> listTask(@PathVariable("task_list_id")UUID taskListId){
            return taskService.listTasks(taskListId)
                    .stream()
                    .map(taskMapper::todDto)
                    .toList();

    }

    @PostMapping
    public TaskDto createTask(@PathVariable("task_list_id")UUID taskListId ,
                              @RequestBody TaskDto taskDto){

        Task createdTask = taskService.createTask(taskListId, taskMapper.fromDto(taskDto));

        return taskMapper.todDto(createdTask);
    }

    @GetMapping(path = "/{task_id}")
    public Optional<TaskDto> getTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId
    ){
        return  taskService.getTask(taskListId, taskId).map(taskMapper::todDto);

    }

    @PutMapping(path = "/{task_id}")
    public TaskDto updateTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId,
            @RequestBody TaskDto taskDto
    ){
       Task updatedTask = taskService.updateTask(taskListId,
               taskId,
               taskMapper.fromDto(taskDto)
       );
       return taskMapper.todDto(updatedTask);
    }

    @DeleteMapping(path = "/{task_id}")
    public void deleteTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId
    ){
        taskService.deleteTask(taskListId, taskId);
    }


}
