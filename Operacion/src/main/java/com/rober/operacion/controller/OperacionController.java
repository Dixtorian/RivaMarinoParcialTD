package com.rober.operacion.controller;

import com.rober.operacion.model.Operacion;
import com.rober.operacion.dto.OperacionDTO;
import com.rober.operacion.repository.OperacionRepository;
import com.rober.operacion.routes.ApiRoutes;
import io.swagger.v3.oas.annotations.Operation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiRoutes.OPERACIONES)
public class OperacionController {

    @Autowired
    private OperacionRepository operacionRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Operation(summary = "Registrar una nueva operación", description = "Registra una operación de cliente con tipo y total")
    @PostMapping(ApiRoutes.REGISTRAR)
    public ResponseEntity<OperacionDTO> registrarOperacion(@RequestBody Operacion operacion) {
        // Guardamos la operación en la base de datos
        Operacion nuevaOperacion = operacionRepository.save(operacion);

        // Convertimos el objeto Operacion a un OperacionDTO para evitar exponer el modelo directamente
        OperacionDTO operacionDTO = modelMapper.map(nuevaOperacion, OperacionDTO.class);

        return ResponseEntity.status(HttpStatus.CREATED).body(operacionDTO);  // Retornamos el DTO de la operación registrada
    }
}
