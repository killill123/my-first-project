package com.example.todobackend.todo.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "toDoList")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ToDo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name="completed", nullable = false)
    private Boolean completed;

    @Column(name = "Importance", nullable = false)
    private int importance;

}
