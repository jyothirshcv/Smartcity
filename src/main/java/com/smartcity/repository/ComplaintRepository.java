package com.smartcity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartcity.model.Complaint;

public interface ComplaintRepository 
        extends JpaRepository<Complaint, Long> {

}