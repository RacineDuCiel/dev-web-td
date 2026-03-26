package com.example.backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Light")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Light {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private Boolean state;

}
