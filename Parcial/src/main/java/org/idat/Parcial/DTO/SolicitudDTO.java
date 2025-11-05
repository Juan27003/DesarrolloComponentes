package org.idat.Parcial.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import org.idat.Parcial.Model.EstadoSolicitud;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "SolicitudDTO")
public class SolicitudDTO {

    @Schema(example = "María González López")
    @NotBlank(message = "EL NOMBRE DEL CLIENTE ES OBLIGATORIO")
    @Size(min = 2, max = 100, message = "EL NOMBRE DEBE TENER ENTRE 2 Y 100 CARACTERES")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "EL NOMBRE SOLO PUEDE CONTENER LETRAS Y ESPACIOS")
    private String cliente;

    @Schema(example = "maria.gonzalez@empresa.com")
    @NotBlank(message = "EL CORREO ELECTRÓNICO ES OBLIGATORIO")
    @Email(message = "EL CORREO ELECTRÓNICO NO ES VÁLIDO")
    @Size(max = 150, message = "EL CORREO NO PUEDE SUPERAR LOS 150 CARACTERES")
    private String email;

    @Schema(example = "Necesito soporte técnico para configurar el acceso remoto")
    @NotBlank(message = "LA DESCRIPCIÓN ES OBLIGATORIA")
    @Size(min = 5, max = 500, message = "LA DESCRIPCIÓN DEBE TENER ENTRE 5 Y 500 CARACTERES")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,!?-]+$", message = "LA DESCRIPCIÓN CONTIENE CARACTERES NO VÁLIDOS")
    private String descripcion;

    @Schema(example = "PENDIENTE")
    @NotNull(message = "EL ESTADO ES OBLIGATORIO")
    private EstadoSolicitud estado;

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }
}