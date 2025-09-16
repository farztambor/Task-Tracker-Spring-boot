package com.farz.tasks.controllers;

import com.farz.tasks.domain.dto.TaskListDto;
import com.farz.tasks.domain.entities.Task;
import com.farz.tasks.domain.entities.TaskList;
import com.farz.tasks.mappers.TaskListMapper;
import com.farz.tasks.services.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping(path = "/task-lists")
    public List<TaskListDto> listTaskList() {
        return taskListService.listTaskList()
                .stream()
                .map(taskListMapper::toDto)
                .toList();
    }

    @PostMapping(path = "/task-lists")
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto){
        TaskList createdTaskList = taskListService.createTaskList(
                taskListMapper.fromDto(taskListDto)
        );
        return taskListMapper.toDto(createdTaskList);
    }

    @GetMapping(path = "/task-lists/{task_list_id}")
    public Optional<TaskListDto> getTaskList(@PathVariable("task_list_id") UUID taskListId){
        return taskListService.getTaskList(taskListId).map(taskListMapper::toDto);
    }

    @PutMapping(path = "/task-lists/{task_list_id}")
    public TaskListDto updateTaskList(
            @PathVariable("task_list_id") UUID taskListId,
            @RequestBody TaskListDto taskListDto
    ){
       TaskList updatedTaskList= taskListService.updateTaskList(
                taskListId,
                taskListMapper.fromDto(taskListDto)

        );

        return taskListMapper.toDto(updatedTaskList);
    }

    @DeleteMapping(path = "/task-lists/{task_list_id}")
    public void deleteTaskList(@PathVariable("task_list_id") UUID taskListId){
            taskListService.deleteTaskList(taskListId);
        }



}
