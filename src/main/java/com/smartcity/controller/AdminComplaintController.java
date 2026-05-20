package com.smartcity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.smartcity.model.Complaint;
import com.smartcity.service.ComplaintService;

@RestController
@RequestMapping("/admin/complaints")
@CrossOrigin("*")
public class AdminComplaintController {

    @Autowired
    private ComplaintService service;

    // UPDATE STATUS
    @PutMapping("/update/{id}")
    public Complaint updateStatus(@PathVariable Long id,
                                  @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    // RESOLVE COMPLAINT
    @PutMapping("/resolve/{id}")
    public Complaint resolveComplaint(@PathVariable Long id) {
        return service.resolveComplaint(id);
    }

    // DELETE COMPLAINT
    @DeleteMapping("/delete/{id}")
    public String deleteComplaint(@PathVariable Long id) {
        return service.deleteComplaint(id);
    }
}