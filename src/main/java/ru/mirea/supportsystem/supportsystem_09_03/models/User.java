package ru.mirea.supportsystem.supportsystem_09_03.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;


@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(min = 5, max = 100)
    @NotBlank
    @NotNull
    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Size(min = 5, max = 255)
    @NotBlank
    @NotNull
    @Column(name = "password", nullable = false)
    private String password;


}