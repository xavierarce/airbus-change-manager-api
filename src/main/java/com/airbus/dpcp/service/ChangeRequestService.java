package com.airbus.dpcp.service;

import com.airbus.dpcp.model.ChangeRequest;
import com.airbus.dpcp.repository.ChangeRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChangeRequestService {

    @Autowired
    private ChangeRequestRepository repository;

    public List<ChangeRequest> getAllRequests() {
        return repository.findAll();
    }

    public ChangeRequest createRequest(ChangeRequest request) {
        // Logic: You could add a check here, like setting a default status
        if (request.getStatus() == null) {
            request.setStatus("PENDING");
        }
        return repository.save(request);
    }
}