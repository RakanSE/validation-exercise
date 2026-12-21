package com.example.eventv.Controller;

import com.example.eventv.Api.ApiResponse;
import com.example.eventv.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents(){
        return ResponseEntity.status(200).body(events);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("event added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("event updated successfully"));
    }


    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index){
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("event deleted successfully"));
    }

    @PutMapping("/capacity/{index}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable int index, @PathVariable int capacity){
        if (capacity <= 25){
            return ResponseEntity.status(400).body(new ApiResponse("capacity should be more than 25"));
        }
        events.get(index).setCapacity(capacity);
        return ResponseEntity.status(200).body(new ApiResponse("capacity changed to " + capacity));
    }


    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchEvent(@PathVariable int id){
        for (Event event : events){
            if (event.getId() == id){
                return ResponseEntity.status(200).body(event);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }
}