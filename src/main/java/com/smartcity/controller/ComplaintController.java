package com.smartcity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.smartcity.dto.ComplaintDTO;
import com.smartcity.model.Complaint;
import com.smartcity.service.ComplaintService;

@RestController
@RequestMapping("/complaints")
@CrossOrigin("*")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    // ADD COMPLAINT
    @PostMapping("/add")
    public Complaint addComplaint(@RequestBody ComplaintDTO dto) {
        return service.addComplaint(dto);
    }

    // VIEW ALL
    @GetMapping("/all")
    public List<Complaint> getAll() {
        return service.getAllComplaints();
    }

    // TRACK BY ID
    @GetMapping("/{id}")
    public Complaint getById(@PathVariable Long id) {
        return service.getComplaintById(id);
    }

    // UPDATE STATUS
    @PutMapping("/update/{id}")
    public Complaint updateStatus(@PathVariable Long id,
                                  @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteComplaint(@PathVariable Long id) {
        return service.deleteComplaint(id);
    }
}