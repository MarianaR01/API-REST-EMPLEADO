package com.example.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entities.Empleado;
import com.example.services.EmpleadoService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    public ResponseEntity<List<Empleado>> findAll(
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size,
            @RequestParam(name = "sortField", defaultValue = "id") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) {

        // Definir criterio de ordenación
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        List<Empleado> empleados;

        // Si vienen parámetros de paginación, usamos Pageable
        if (page != null && size != null) {
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Empleado> pageEmpleados = empleadoService.findAll(pageable);
            empleados = pageEmpleados.getContent();
        } else {
            // Si no hay paginación, devolvemos lista ordenada
            empleados = empleadoService.findAll(sort);
        }

        return new ResponseEntity<>(empleados, HttpStatus.OK);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Map<String, Object>> saveEmpleado(@Valid @RequestBody Empleado empleado, BindingResult results) {
        
        ResponseEntity<Map<String, Object>> responseEntity = null;

        Map<String, Object> responseAsMap = new HashMap<>();

        if (results.hasErrors()) {

            List<ObjectError> objectErrors = results.getAllErrors();

            List<String> mensajeError = new ArrayList<>();

            objectErrors.stream().forEach(objectError -> mensajeError.add(objectError.getDefaultMessage()));

            responseAsMap.put("errores", mensajeError);
            responseAsMap.put("empleado", empleado);

            responseEntity = new ResponseEntity<Map<String, Object>>(responseAsMap, HttpStatus.BAD_REQUEST);

            return responseEntity;
            
        }

        try {

            Empleado empleadoGuardado = empleadoService.save(empleado);
            String mensaje = "El empleado ha sido creado exitosamente";
            responseAsMap.put("mensaje", mensaje);
            responseAsMap.put("empleado", empleadoGuardado);
            responseEntity = new ResponseEntity<Map<String, Object>>(responseAsMap, HttpStatus.CREATED);
            
        } catch (DataAccessException e) {
            
            String errorMessage = "El empleado no se ha podido crear y la causa mas probable " + e.getMostSpecificCause();
            responseAsMap.put("error", errorMessage);
            responseEntity = new ResponseEntity<Map<String, Object>>(responseAsMap, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        return responseEntity;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> findEmpleadoById(@PathVariable Integer id) {

        ResponseEntity<Map<String, Object>> responseEntity = null;
        var responseAsMap = new HashMap<String, Object>();

        try {
            
            Empleado empleado = empleadoService.findById(id);
            if (empleado != null) {

                String successMessage = "Se ha encontrado el empleado con id " + id;
                responseAsMap.put("mensaje", successMessage);
                responseAsMap.put("empleado", empleado);
                responseEntity = new ResponseEntity<Map<String,Object>>(responseAsMap, HttpStatus.OK);
                
            } else {

                String notFoundMessage = "El empleado con id " + id + ", no ha sido encontrado";
                responseAsMap.put("mensaje", notFoundMessage);
                responseEntity = new ResponseEntity<Map<String,Object>>(responseAsMap, HttpStatus.NOT_FOUND);
                
            }
        } catch (DataAccessException e) {
            
            String errorMessage = "Error grave y la causa mas probable es: " + e.getMostSpecificCause().getMessage();

            responseAsMap.put("mensaje", errorMessage);
            responseEntity = new ResponseEntity<Map<String,Object>>(responseAsMap, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return responseEntity;

    }
    
}
