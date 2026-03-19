package com.airbus.dpcp.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "change_requests")
@Data // This automatically creates getters/setters thanks to Lombok
public class ChangeRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private String status = "PENDING";
}