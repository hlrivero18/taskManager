package com.crud.taskManager.service;

import com.crud.taskManager.dto.TaskRequestDTO;
import com.crud.taskManager.exception.TaskNotFoundException;
import com.crud.taskManager.model.Task;
import com.crud.taskManager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(TaskRequestDTO dto){

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        return taskRepository.save(task);
    }

    public Page<Task> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    public Task getTaskById(Long id){
        return taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException(id));
    }

    public Task updateTask(Long id, Task updateTask){
        Task existingTask = getTaskById(id);

        existingTask.setDescription(updateTask.getDescription());
        existingTask.setTitle(updateTask.getTitle());
        existingTask.setCompleted(updateTask.isCompleted());

        return taskRepository.save(existingTask);
    }

    public Task deleteTaskById(Long id){
        Task existingTask = getTaskById(id);
        taskRepository.deleteById(id);

        return existingTask;
    }

}
