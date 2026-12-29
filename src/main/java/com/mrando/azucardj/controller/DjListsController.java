package com.mrando.azucardj.controller;

import java.util.List;

import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.DTO.DjListRequest;
import com.mrando.azucardj.service.DjListsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lists")
@Tag(name = "DjLists", description = "Gestión de listas de reproducción DJ")
public class DjListsController {

    @Autowired
    private DjListsService djListsService;

    @GetMapping
    @Operation(summary = "Listar DjLists", description = "Retorna todas las listas de reproducción DJ")
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente")
    public List<DjListDTO> fetch() {
        return djListsService.fetch();
    }

    @PostMapping
    @Operation(summary = "Crear DjList", description = "Registra una nueva lista de reproducción DJ")
    @ApiResponse(responseCode = "200", description = "DjList creada exitosamente")
    public void save(
        @RequestBody DjListRequest djListRequest,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        djListsService.save(djListRequest, userDetails.getUsername());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar DjList", description = "Actualiza una lista de reproducción DJ existente")
    @ApiResponse(responseCode = "200", description = "DjList actualizada exitosamente")
    public void update(
        @PathVariable Integer id,
        @RequestBody DjListRequest djListRequest,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        djListsService.update(id, djListRequest, userDetails.getUsername());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar DjList por ID", description = "Retorna una lista de reproducción dado su ID")
    @ApiResponse(responseCode = "200", description = "DjList encontrada")
    @ApiResponse(responseCode = "404", description = "DjList no encontrada")
    public DjListDTO getById(@PathVariable Integer id, Model model) {
        model.addAttribute("id", id);
        return djListsService.findById(id);
    }

    @GetMapping("/owner/{idOwner}")
    @Operation(summary = "Buscar DjLists por propietario", description = "Retorna listas de reproducción de un usuario dado su ID")
    @ApiResponse(responseCode = "200", description = "Listas del propietario obtenidas exitosamente")
    public List<DjListDTO> getByOwner(@PathVariable Integer idOwner, Model model) {
        model.addAttribute("idOwner", idOwner);
        return djListsService.findByOwner(idOwner);
    }

    @GetMapping("/item/{idItem}")
    @Operation(summary = "Buscar DjLists por ítem", description = "Retorna listas de reproducción que contienen el ítem dado")
    @ApiResponse(responseCode = "200", description = "Listas obtenidas exitosamente")
    public List<DjListDTO> getByItem(@PathVariable Integer idItem) {
        return djListsService.findByItem(idItem);
    }

    @GetMapping("/theme/{idTheme}")
    @Operation(summary = "Buscar DjLists por tema", description = "Retorna listas de reproducción que contienen ítems con el tema dado")
    @ApiResponse(responseCode = "200", description = "Listas obtenidas exitosamente")
    public List<DjListDTO> getByTheme(@PathVariable Integer idTheme) {
        return djListsService.findByTheme(idTheme);
    }

    @GetMapping("/genre/{idGenre}")
    @Operation(summary = "Buscar DjLists por género", description = "Retorna listas de reproducción cuyos ítems pertenecen al género dado")
    @ApiResponse(responseCode = "200", description = "Listas obtenidas exitosamente")
    public List<DjListDTO> getByGenre(@PathVariable Integer idGenre) {
        return djListsService.findByGenre(idGenre);
    }

    @GetMapping("/artist/{idArtist}")
    @Operation(summary = "Buscar DjLists por artista", description = "Retorna listas de reproducción cuyos ítems incluyen al artista dado")
    @ApiResponse(responseCode = "200", description = "Listas obtenidas exitosamente")
    public List<DjListDTO> getByArtist(@PathVariable Integer idArtist) {
        return djListsService.findByArtist(idArtist);
    }

}