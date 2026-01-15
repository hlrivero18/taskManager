package com.crud.taskManager.controller;

import com.crud.taskManager.dto.TaskRequestDTO;
import com.crud.taskManager.dto.TaskResponseDTO;
import com.crud.taskManager.interfaces.IAdapter;
import com.crud.taskManager.model.Task;
import com.crud.taskManager.service.TaskService;
import com.crud.taskManager.service.context.Context;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    private final Context context;

   private final TaskService taskService;

   public TaskController(TaskService taskService, Context context) {
        this.taskService = taskService;
        this.context = context;
   }

   @GetMapping
   public ResponseEntity<Page<TaskResponseDTO>> getTasks(
           @PageableDefault(size = 2, sort = "id") Pageable pageable) {
       Page<Task> page =taskService.getAllTasks(pageable);

       Page<TaskResponseDTO> response = page.map(
               task -> new TaskResponseDTO(
                       task.getId(),
                       task.getTitle(),
                       task.getDescription()
               )
       );

       return ResponseEntity.ok(response);
   }

   @PostMapping
   public ResponseEntity<TaskResponseDTO> createTask(
           @Valid @RequestBody
           TaskRequestDTO dto
   ){
       Task task = taskService.createTask(dto);

       TaskResponseDTO response = new TaskResponseDTO(
               task.getId(), task.getTitle(), task.getDescription()
       );

       return ResponseEntity.status(HttpStatus.CREATED).body(response);
   }

   @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
       IAdapter erp = context.getAdapter("erp");
       erp.productos();
       return taskService.getTaskById(id);
   }

   @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task){
       return taskService.updateTask(id, task);
   }

   @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
       Task taskDeleted = taskService.deleteTaskById(id);
       return "Eliminada la tarea " + taskDeleted.getTitle() + " con exito";
   }
}
