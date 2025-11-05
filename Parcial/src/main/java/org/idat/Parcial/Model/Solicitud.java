package org.idat.Parcial.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Schema(name = "Solicitud")
public class Solicitud {

    @Schema(example = "1")
    private int id;

    @Schema(example = "María González López")
    @Size(min = 2, max = 100, message = "EL NOMBRE DEBE TENER ENTRE 2 Y 100 CARACTERES")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "EL NOMBRE SOLO PUEDE CONTENER LETRAS Y ESPACIOS")
    private String cliente;

    @Schema(example = "maria.gonzalez@empresa.com")
    @Size(max = 150, message = "EL CORREO NO PUEDE SUPERAR LOS 150 CARACTERES")
    private String email;

    @Schema(example = "Necesito soporte técnico para configurar el acceso remoto")
    @Size(min = 5, max = 500, message = "LA DESCRIPCIÓN DEBE TENER ENTRE 5 Y 500 CARACTERES")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,!?-]+$", message = "LA DESCRIPCIÓN CONTIENE CARACTERES NO VÁLIDOS")
    private String descripcion;

    @Schema(example = "PENDIENTE")
    private EstadoSolicitud estado;

    public Solicitud() {}

    public Solicitud(int id, String cliente, String email, String descripcion, EstadoSolicitud estado) {
        this.id = id;
        this.cliente = cliente;
        this.email = email;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }
}