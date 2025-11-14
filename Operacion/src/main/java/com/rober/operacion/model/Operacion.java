package com.rober.operacion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Operacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOperacion;

    @NotNull(message = "El idCliente no puede ser nulo")
    private Long idCliente;

    @NotNull(message = "El tipo de operación no puede ser nulo")
    @Pattern(regexp = "^[A-Za-z]+$", message = "El tipo de operación debe ser alfabético")
    private String tipoOperacion;

    @NotNull(message = "El total no puede ser nulo")
    private Double total;
}
