package com.example.projectv.Controller;

import com.example.projectv.Api.ApiResponse;
import com.example.projectv.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getProjects(){
        return ResponseEntity.status(200).body(projects);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("project added successfully"));
    }


    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateProject(@PathVariable int index, @RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        projects.set(index, project);
        return ResponseEntity.status(200).body(new ApiResponse("project updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteProject(@PathVariable int index){
        projects.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("project deleted successfully"));
    }


    @PutMapping("/status/{index}")
    public ResponseEntity<?> changeStatus(@PathVariable int index){
        Project project = projects.get(index);
        if (project.getStatus().equals("Completed")){
            project.setStatus("Not Started");
        } else {
            project.setStatus("Completed");
        }
        return ResponseEntity.status(200).body(new ApiResponse("status changed to " + project.getStatus()));
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchProject(@PathVariable String title){
        for (Project project : projects){
            if (project.getTitle().equalsIgnoreCase(title)){
                return ResponseEntity.status(200).body(project);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }


    @GetMapping("/company/{companyName}")
    public ResponseEntity<?> getByCompany(@PathVariable String companyName){
        ArrayList<Project> result = new ArrayList<>();
        for (Project project : projects){
            if (project.getCompanyName().equalsIgnoreCase(companyName)){
                result.add(project);
            }
        }
        return ResponseEntity.status(200).body(result);
    }
}