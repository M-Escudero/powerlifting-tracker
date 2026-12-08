package com.m.escudero.powerlifting_tracker.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EntrenamientoRequestDTO(@NotNull LocalDate fecha, String comentario) {
}
