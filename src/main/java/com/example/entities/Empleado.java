package com.example.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.entities.model.Genero;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "empleados")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Empleado implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @NotNull(message = "El nombre del empleado no puede ser nulo, es decir, tiene que existir")
    @NotEmpty(message = "El nombre del empleado no puede estar vacio")
    @Size(min = 4, max = 25, message = "El nombre del empleado no puede tener menos de 4 caracteres y mas de 25")
    private String nombre;

    @NotNull(message = "El primer apellido del empleado no puede ser nulo, es decir, tiene que existir")
    @NotEmpty(message = "El primer apellido del empleado no puede estar vacio")
    @Size(min = 4, max = 25, message = "El primer apellido del empleado no puede tener menos de 4 caracteres y mas de 25")
    private String primerApellido;

    @NotNull(message = "El segundo apellido del empleado no puede ser nulo, es decir, tiene que existir")
    @NotEmpty(message = "El segundo apellido del empleado no puede estar vacio")
    @Size(min = 4, max = 25, message = "El segundo apellido del empleado no puede tener menos de 4 caracteres y mas de 25")
    private String segundoApellido;

    @NotNull(message = "La fecha de alta del empleado no puede ser nulo, es decir, tiene que existir")
    private LocalDate fechaAlta;

    @Min(value = 0, message = "El salario del empleado no puede ser negativo")
    private double salario;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "El genero del empleado no puede ser nulo, es decir, tiene que existir")
    private Genero genero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Departamento departamento;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @JoinColumn(name = "empleado_id", referencedColumnName = "id")
    @Builder.Default
    private List<Telefono> telefonos = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @JoinColumn(name = "empleado_id", referencedColumnName = "id")
    @Builder.Default
    private List<Correo> correos = new ArrayList<>();

    private String imagenEmpleado;

}
