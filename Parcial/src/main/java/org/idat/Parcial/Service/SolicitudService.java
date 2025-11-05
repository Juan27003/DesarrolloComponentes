package org.idat.Parcial.Service;

import org.idat.Parcial.DTO.SolicitudDTO;
import org.idat.Parcial.Model.Solicitud;

import java.util.List;

public interface SolicitudService {
    Solicitud crearSolicitud(SolicitudDTO dto);
    List<Solicitud> listarSolicitudes();
    Solicitud obtenerSolicitudPorId(int id);
    Solicitud actualizarSolicitud(int id, SolicitudDTO dto);
    void eliminarSolicitud(int id);
}
