package com.mrando.azucardj.controller;

import java.util.List;

import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.DTO.ItemRequest;
import com.mrando.azucardj.service.ItemsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/items")
@Tag(name = "Items", description = "Gestión de ítems de una DjList")
public class ItemsController {

    @Autowired
    private ItemsService itemsService;

    @GetMapping
    @Operation(summary = "Listar ítems", description = "Retorna todos los ítems registrados")
    @ApiResponse(responseCode = "200", description = "Lista de ítems obtenida exitosamente")
    public List<ItemDTO> fetch() {
        return itemsService.fetch();
    }

    @PostMapping
    @Operation(summary = "Crear ítem", description = "Registra un nuevo ítem en una DjList")
    @ApiResponse(responseCode = "200", description = "Ítem creado exitosamente")
    public ItemDTO save(
        @RequestBody ItemRequest itemRequest,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return itemsService.save(itemRequest, userDetails.getUsername());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ítem", description = "Actualiza un ítem existente en una DjList")
    @ApiResponse(responseCode = "200", description = "Ítem actualizado exitosamente")
    public ItemDTO update(
        @PathVariable Integer id,
        @RequestBody ItemRequest itemRequest,
        @AuthenticationPrincipal UserDetails userDetails) {
        return itemsService.update(id, itemRequest, userDetails.getUsername());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ítem por ID", description = "Retorna un ítem dado su ID")
    @ApiResponse(responseCode = "200", description = "Ítem encontrado")
    @ApiResponse(responseCode = "404", description = "Ítem no encontrado")
    public ItemDTO getById(@PathVariable Integer id) {
        return itemsService.findById(id);
    }

    @GetMapping("/owner/{idOwner}")
    @Operation(summary = "Buscar ítems por propietario", description = "Retorna ítems de un usuario dado su ID")
    @ApiResponse(responseCode = "200", description = "Ítems del propietario obtenidos exitosamente")
    public List<ItemDTO> getByOwner(@PathVariable Integer idOwner) {
        return itemsService.findByOwner(idOwner);
    }

    @GetMapping("/theme/{idTheme}")
    @Operation(summary = "Buscar ítems por tema", description = "Retorna ítems asociados a un tema dado su ID")
    @ApiResponse(responseCode = "200", description = "Ítems del tema obtenidos exitosamente")
    public List<ItemDTO> getByTheme(@PathVariable Integer idTheme) {
        return itemsService.findByTheme(idTheme);
    }

    @GetMapping("/genre/{idGenre}")
    @Operation(summary = "Buscar ítems por género", description = "Retorna ítems cuyo tema pertenece al género dado")
    @ApiResponse(responseCode = "200", description = "Ítems del género obtenidos exitosamente")
    public List<ItemDTO> getByGenre(@PathVariable Integer idGenre) {
        return itemsService.findByGenre(idGenre);
    }

    @GetMapping("/djlist/{idDjList}")
    @Operation(summary = "Buscar ítems por DjList", description = "Retorna ítems pertenecientes a una DjList dado su ID")
    @ApiResponse(responseCode = "200", description = "Ítems de la DjList obtenidos exitosamente")
    public List<ItemDTO> getByDjList(@PathVariable Integer idDjList) {
        return itemsService.findByDjList(idDjList);
    }

    @GetMapping("/artist/{idArtist}")
    @Operation(summary = "Buscar ítems por artista", description = "Retorna ítems cuyo tema incluye al artista dado")
    @ApiResponse(responseCode = "200", description = "Ítems del artista obtenidos exitosamente")
    public List<ItemDTO> getByArtist(@PathVariable Integer idArtist) {
        return itemsService.findByArtist(idArtist);
    }

}