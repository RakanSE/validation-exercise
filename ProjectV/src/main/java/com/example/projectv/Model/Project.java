package com.example.projectv.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {


    @NotNull(message = "ID cannot be Empty")
    @Min(value = 100 , message = "ID length should be more than 2")
    private int id;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 9, message = "Title length should be more than 8")
    private String title;

    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 16, message = "Description length should be more than 15")
    private String description;

    @NotEmpty(message = "Status cannot be empty")
    @Pattern(regexp = "^(Not Started|In Progress|Completed)$", message = "Status should be Not Started or In Progress or Completed")
    private String status;

    @NotEmpty(message ="Company Name cannot be empty")
    @Size(min = 7, message = "Company name length should be more than 6")
    private String companyName;


}
