package com.smartcity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartcity.dto.ComplaintDTO;
import com.smartcity.model.Complaint;
import com.smartcity.repository.ComplaintRepository;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    // ADD COMPLAINT
    public Complaint addComplaint(ComplaintDTO dto) {

        Complaint complaint = new Complaint();

        complaint.setTitle(dto.getTitle());
        complaint.setDescription(dto.getDescription());
        complaint.setLocation(dto.getLocation());
        complaint.setStatus("Pending");

        return repo.save(complaint);
    }

    // VIEW ALL
    public List<Complaint> getAllComplaints() {
        return repo.findAll();
    }

    // TRACK BY ID
    public Complaint getComplaintById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE STATUS
    public Complaint updateStatus(Long id, String status) {

        Complaint complaint = repo.findById(id).orElse(null);

        if (complaint != null) {
            complaint.setStatus(status);
            return repo.save(complaint);
        }

        return null;
    }

    // RESOLVE COMPLAINT
    public Complaint resolveComplaint(Long id) {

        Complaint complaint = repo.findById(id).orElse(null);

        if (complaint != null) {
            complaint.setStatus("Resolved");
            return repo.save(complaint);
        }

        return null;
    }

    // DELETE
    public String deleteComplaint(Long id) {
        repo.deleteById(id);
        return "Complaint deleted successfully";
    }

    // DASHBOARD METHODS

    public long getTotalComplaints() {
        return repo.count();
    }

    public long getPendingComplaints() {
        return repo.findAll()
                .stream()
                .filter(c -> "Pending".equalsIgnoreCase(c.getStatus()))
                .count();
    }

    public long getResolvedComplaints() {
        return repo.findAll()
                .stream()
                .filter(c -> "Resolved".equalsIgnoreCase(c.getStatus()))
                .count();
    }
}