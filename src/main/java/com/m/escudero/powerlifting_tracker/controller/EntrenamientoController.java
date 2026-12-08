package com.m.escudero.powerlifting_tracker.controller;

import com.m.escudero.powerlifting_tracker.dto.EntrenamientoRequestDTO;
import com.m.escudero.powerlifting_tracker.dto.EntrenamientoResponseDTO;
import com.m.escudero.powerlifting_tracker.entity.Entrenamiento;
import com.m.escudero.powerlifting_tracker.entity.Usuario;
import com.m.escudero.powerlifting_tracker.service.EntrenamientoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/entrenamientos")
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    public EntrenamientoController(EntrenamientoService entrenamientoService) {
        this.entrenamientoService = entrenamientoService;
    }

    @PostMapping
    public EntrenamientoResponseDTO crear(@Valid @RequestBody EntrenamientoRequestDTO request, @RequestParam Long usuarioId){
        Entrenamiento entrenamiento = new Entrenamiento();
        entrenamiento.setFecha(request.fecha());
        entrenamiento.setComentario(request.comentario());
        Entrenamiento entrenamientoOficial = entrenamientoService.crear(usuarioId, entrenamiento);
        EntrenamientoResponseDTO entrenamientoDTO = new EntrenamientoResponseDTO(entrenamientoOficial.getId(),
                entrenamientoOficial.getFecha(), entrenamientoOficial.getComentario(), usuarioId, entrenamientoOficial.getUsuario().getNombre() );
        return entrenamientoDTO;
    }

    @GetMapping
    public List<EntrenamientoResponseDTO> listar(){
        List<Entrenamiento> entrenamientos = entrenamientoService.listar();
        List<EntrenamientoResponseDTO> resultado = new ArrayList<>();

        for (Entrenamiento emtrenamiento : entrenamientos){
            EntrenamientoResponseDTO entrenamientoDTO = new EntrenamientoResponseDTO(emtrenamiento.getId(), emtrenamiento.getFecha(),
                    emtrenamiento.getComentario(), emtrenamiento.getUsuario().getId(), emtrenamiento.getUsuario().getNombre());
            resultado.add(entrenamientoDTO);
        }
        return resultado;
    }

    @GetMapping("/{id}")
    public EntrenamientoResponseDTO buscarPorId(@PathVariable Long id){
        Entrenamiento entrenamiento = entrenamientoService.buscarPorId(id);
        EntrenamientoResponseDTO entrenamientoDTO = new EntrenamientoResponseDTO(entrenamiento.getId(), entrenamiento.getFecha(),
                entrenamiento.getComentario(), entrenamiento.getUsuario().getId(), entrenamiento.getUsuario().getNombre());
        return entrenamientoDTO;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        entrenamientoService.eliminar(id);
    }
}
