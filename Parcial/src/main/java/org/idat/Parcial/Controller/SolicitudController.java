package org.idat.Parcial.Controller;

import jakarta.validation.Valid;
import org.idat.Parcial.DTO.SolicitudDTO;
import org.idat.Parcial.Model.Solicitud;
import org.idat.Parcial.Service.SolicitudService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController
@RequestMapping("/solicitudes")
@Tag(name = "Solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @Operation(summary = "Crear solicitud")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error de validación",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Error de formato en enum EstadoSolicitud",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<Solicitud> crearSolicitud(@Valid @RequestBody SolicitudDTO dto) {
        return ResponseEntity.ok(solicitudService.crearSolicitud(dto));
    }

    @Operation(summary = "Listar solicitudes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de solicitudes obtenida"),
            @ApiResponse(responseCode = "204", description = "No hay solicitudes registradas")
    })
    @GetMapping
    public ResponseEntity<List<Solicitud>> listarSolicitudes() {
        List<Solicitud> solicitudes = solicitudService.listarSolicitudes();
        if (solicitudes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(solicitudes);
    }

    @Operation(summary = "Obtener solicitud por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud encontrada"),
            @ApiResponse(responseCode = "400", description = "Solicitud no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> obtenerSolicitud(@PathVariable int id) {
        return ResponseEntity.ok(solicitudService.obtenerSolicitudPorId(id));
    }

    @Operation(summary = "Actualizar solicitud")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error de validación",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Error de formato en enum EstadoSolicitud",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> actualizarSolicitud(@PathVariable int id, @Valid @RequestBody SolicitudDTO dto) {
        return ResponseEntity.ok(solicitudService.actualizarSolicitud(id, dto));
    }

    @Operation(summary = "Eliminar solicitud")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud eliminada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarSolicitud(@PathVariable int id) {
        solicitudService.eliminarSolicitud(id);
        return ResponseEntity.ok("SOLICITUD ELIMINADA CORRECTAMENTE");
    }

    @Schema(description = "Respuesta de error estandarizada")
    public static class ErrorResponse {
        @Schema(description = "Indica si ocurrió un error", example = "true")
        public boolean error;

        @Schema(description = "Tipo de error", example = "ERROR DE VALIDACIÓN")
        public String tipoError;

        @Schema(description = "Detalles del error",
                example = "[\"CLIENTE: EL NOMBRE DEL CLIENTE ES OBLIGATORIO\", \"EMAIL: EL CORREO ELECTRÓNICO NO ES VÁLIDO\"]")
        public Object detalles;

        @Schema(description = "Hora en que ocurrió el error", example = "14:30:45.123")
        public String hora;
    }
}