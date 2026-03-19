package com.airbus.dpcp.controller;

import com.airbus.dpcp.model.ChangeRequest;
import com.airbus.dpcp.service.ChangeRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/change-requests")
@CrossOrigin(origins = "http://localhost:4200") // This allows your future Angular app to call the API
public class ChangeRequestController {

    @Autowired
    private ChangeRequestService service;

    @GetMapping
    public List<ChangeRequest> getAll() {
        return service.getAllRequests();
    }

    @PostMapping
    public ChangeRequest create(@RequestBody ChangeRequest request) {
        return service.createRequest(request);
    }
}