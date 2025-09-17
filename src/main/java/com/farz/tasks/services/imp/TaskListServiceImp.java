package com.farz.tasks.services.imp;

import com.farz.tasks.domain.entities.TaskList;
import com.farz.tasks.repositories.TaskListRepository;
import com.farz.tasks.services.TaskListService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskListServiceImp implements TaskListService {
    private  final TaskListRepository taskListRepository;

    public TaskListServiceImp(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<TaskList> listTaskList() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(null != taskList.getId()){
            throw new IllegalArgumentException("TaskList already has an ID");
        }

        if(null == taskList.getTitle() || taskList.getTitle().isBlank()){
            throw  new IllegalArgumentException("Task list title must be present!");
        }

        LocalDateTime now = LocalDateTime.now();

        return  taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now

        ));

    }

    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }

    @Transactional
    @Override
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
        if(null == taskList.getId()){
            throw new IllegalArgumentException("Task List must have an Id");
        }

        if(!Objects.equals(taskListId , taskList.getId())){
            throw  new IllegalArgumentException("Attempting to change task list ID, It is not implemented");
        }

        TaskList existingTaskList = taskListRepository.findById(taskListId).orElseThrow(()->new IllegalArgumentException("Task List not found"));

        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setUpdated(LocalDateTime.now());
        return  taskListRepository.save(existingTaskList);

    }

    @Override
    public void deleteTaskList(UUID taskListId) {
        taskListRepository.deleteById(taskListId);
    }
}
