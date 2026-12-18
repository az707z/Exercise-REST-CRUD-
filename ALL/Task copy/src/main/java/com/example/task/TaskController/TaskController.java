package com.example.task.TaskController;


import com.example.task.Task.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {


    ArrayList<Task> tasks = new ArrayList<>();


    @PostMapping("/add")
    public String addTask(@RequestBody Task task) {
        tasks.add(task);

        return "The Task Did Added.";
    }

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    @PutMapping("/update/{index}")
    public String updateTask(@PathVariable int index ,@RequestBody Task task ){
        tasks.set(index, task);
        return "Task updated successfully.";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteTask(@PathVariable int index){
      tasks.remove(index);
      return "Task deleted successfully.";

    }

    @GetMapping("/change/{index}")
public String changeStatus(@PathVariable int index){
        if(tasks.get(index).isStatus()==false) {
            tasks.get(index).setStatus(true);
        }
            else{
                tasks.get(index).setStatus(false);
            }
        return "Task changed successfully.";
    }
    @GetMapping("/search/{title}")
    public Task searchTask(@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;
    }
}


