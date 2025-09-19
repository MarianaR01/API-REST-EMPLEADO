package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.entities.Correo;
import com.example.entities.Departamento;
import com.example.entities.Empleado;
import com.example.entities.Telefono;
import com.example.entities.model.Genero;
import com.example.services.CorreoService;
import com.example.services.DepartamentoService;
import com.example.services.EmpleadoService;
import com.example.services.TelefonoService;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
public class CreateSampleEmployees {

    @Bean
    public CommandLineRunner samplesData(
            EmpleadoService empleadoService,
            DepartamentoService departamentoService,
            TelefonoService telefonoService,
            CorreoService correoService) {

        return args -> {

            // Crear departamentos
            Departamento dept1 = Departamento.builder().nombre("Recursos Humanos").build();
            Departamento dept2 = Departamento.builder().nombre("IT").build();
            Departamento dept3 = Departamento.builder().nombre("Marketing").build();

            departamentoService.save(dept1);
            departamentoService.save(dept2);
            departamentoService.save(dept3);

            // Crear empleados
            Empleado emp1 = Empleado.builder()
                    .nombre("Juan")
                    .primerApellido("Pérez")
                    .segundoApellido("Gómez")
                    .fechaAlta(LocalDate.of(2022, 5, 10))
                    .salario(2500)
                    .genero(Genero.HOMBRE)
                    .departamento(dept1)
                    .build();

            Empleado emp2 = Empleado.builder()
                    .nombre("María")
                    .primerApellido("López")
                    .segundoApellido("Martínez")
                    .fechaAlta(LocalDate.of(2023, 1, 15))
                    .salario(3200)
                    .genero(Genero.MUJER)
                    .departamento(dept2)
                    .build();

            Empleado emp3 = Empleado.builder()
                    .nombre("Carlos")
                    .primerApellido("Santos")
                    .segundoApellido("Ruiz")
                    .fechaAlta(LocalDate.of(2021, 9, 5))
                    .salario(2800)
                    .genero(Genero.HOMBRE)
                    .departamento(dept3)
                    .build();

            empleadoService.save(emp1);
            empleadoService.save(emp2);
            empleadoService.save(emp3);

            // Crear teléfonos
            Telefono t1 = Telefono.builder().numero("555-1234").empleado(emp1).build();
            Telefono t2 = Telefono.builder().numero("555-5678").empleado(emp2).build();
            Telefono t3 = Telefono.builder().numero("555-8765").empleado(emp3).build();

            telefonoService.save(t1);
            telefonoService.save(t2);
            telefonoService.save(t3);

            // Crear correos
            Correo c1 = Correo.builder().email("juan.perez@example.com").empleado(emp1).build();
            Correo c2 = Correo.builder().email("maria.lopez@example.com").empleado(emp2).build();
            Correo c3 = Correo.builder().email("carlos.santos@example.com").empleado(emp3).build();

            correoService.save(c1);
            correoService.save(c2);
            correoService.save(c3);

            // Asociar teléfonos y correos a los empleados
            emp1.setTelefonos(Arrays.asList(t1));
            emp1.setCorreos(Arrays.asList(c1));

            emp2.setTelefonos(Arrays.asList(t2));
            emp2.setCorreos(Arrays.asList(c2));

            emp3.setTelefonos(Arrays.asList(t3));
            emp3.setCorreos(Arrays.asList(c3));

            empleadoService.save(emp1);
            empleadoService.save(emp2);
            empleadoService.save(emp3);

        };
    }
}

