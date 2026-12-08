package com.m.escudero.powerlifting_tracker.dto;

import java.time.LocalDate;

public record EntrenamientoResponseDTO(Long id, LocalDate fecha, String comentario, Long usuarioId, String nombreUsuario){
}
