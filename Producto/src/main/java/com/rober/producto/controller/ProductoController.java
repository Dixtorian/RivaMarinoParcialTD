package com.rober.producto.controller;

import com.rober.producto.dto.ProductoDTO;
import com.rober.producto.model.Producto;
import com.rober.producto.repository.ProductoRepository;
import com.rober.producto.routes.ApiRoutes;
import io.swagger.v3.oas.annotations.Operation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiRoutes.PRODUCTOS)
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Operation(summary = "Actualizar el precio de un producto", description = "Actualiza el precio de un producto existente")
    @PostMapping(ApiRoutes.ACTUALIZAR_PRECIO)
    public ResponseEntity<ProductoDTO> actualizarPrecio(@RequestBody Producto producto) {
        Producto productoExistente = productoRepository.findById(producto.getIdProducto()).orElse(null);

        if (productoExistente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);  // Si el producto no existe
        }

        // Actualizar el precio
        productoExistente.setPrecio(producto.getPrecio());
        Producto actualizado = productoRepository.save(productoExistente);

        // Convertir Producto a ProductoDTO usando ModelMapper
        ProductoDTO productoDTO = modelMapper.map(actualizado, ProductoDTO.class);

        return ResponseEntity.ok(productoDTO);  // Devolver el ProductoDTO actualizado
    }
}
