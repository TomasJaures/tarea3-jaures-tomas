package com.example.demo.dto;

import java.time.LocalDate;

public record PrestamoValidatorDTO (String codigo_libro, String rut_usuario, String tipo_usuario, LocalDate fecha_prestamo, LocalDate fecha_devolucion){}
