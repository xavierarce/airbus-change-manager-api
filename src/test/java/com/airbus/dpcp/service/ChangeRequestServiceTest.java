package com.airbus.dpcp.service;

import com.airbus.dpcp.model.ChangeRequest;
import com.airbus.dpcp.repository.ChangeRequestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ChangeRequestServiceTest {

    @Mock
    private ChangeRequestRepository repository;

    @InjectMocks
    private ChangeRequestService service;

    @Test
    public void testCreateRequestSetsPendingStatus() {
        // Arrange
        ChangeRequest request = new ChangeRequest();
        request.setTitle("Test Change");
        
        when(repository.save(request)).thenReturn(request);

        // Act
        ChangeRequest savedRequest = service.createRequest(request);

        // Assert
        assertEquals("PENDING", savedRequest.getStatus());
    }
}