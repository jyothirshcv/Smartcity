package com.smartcity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import com.smartcity.service.ComplaintService;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private ComplaintService service;

    @GetMapping("/stats")
    public Map<String, Long> getDashboardStats(){

        Map<String, Long> stats = new HashMap<>();

        stats.put("total", service.getTotalComplaints());
        stats.put("pending", service.getPendingComplaints());
        stats.put("resolved", service.getResolvedComplaints());

        return stats;
    }
}