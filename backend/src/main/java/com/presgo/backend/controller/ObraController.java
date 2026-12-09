package com.presgo.backend.controller;

import com.presgo.backend.model.EstadoObra;
import com.presgo.backend.model.Obra;
import com.presgo.backend.repository.ObraRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/obras")
public class ObraController {

    private final ObraRepository obraRepository;

    public ObraController(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    @GetMapping
    public List<Obra> listar() {
        return obraRepository.findAll();
    }

    @GetMapping("/{id}")
    public Obra obtener(@PathVariable Long id) {
        return obraRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Obra no encontrada: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Obra crear(@Valid @RequestBody ObraRequest request) {
        Obra obra = new Obra();
        obra.setNombre(request.nombre());
        obra.setCliente(request.cliente());
        obra.setDireccion(request.direccion());
        obra.setCiudad(request.ciudad());
        obra.setEstado(EstadoObra.BORRADOR);
        return obraRepository.save(obra);
    }

    @PutMapping("/{id}")
    public Obra actualizar(@PathVariable Long id, @Valid @RequestBody ObraRequest request) {
        Obra obra = obtener(id);
        obra.setNombre(request.nombre());
        obra.setCliente(request.cliente());
        obra.setDireccion(request.direccion());
        obra.setCiudad(request.ciudad());
        return obraRepository.save(obra);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        if (!obraRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Obra no encontrada: " + id);
        }
        obraRepository.deleteById(id);
    }
}
