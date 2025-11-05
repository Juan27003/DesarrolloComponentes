package org.idat.Parcial.Service;

import org.idat.Parcial.DTO.SolicitudDTO;
import org.idat.Parcial.Model.Solicitud;
import org.idat.Parcial.Model.EstadoSolicitud;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    private static final String DATA_DIR = "src/main/resources/data/";
    private static final String FILE_PATH = DATA_DIR + "solicitudes.txt";
    private final List<Solicitud> solicitudes = new ArrayList<>();

    public SolicitudServiceImpl() {
        crearDirectorioSiNoExiste();
        cargarDesdeArchivo();
    }

    private void crearDirectorioSiNoExiste() {
        try {
            Path directorio = Paths.get(DATA_DIR);
            if (!Files.exists(directorio)) {
                Files.createDirectories(directorio);
                System.out.println("DIRECTORIO CREADO: " + DATA_DIR);
            }
        } catch (IOException e) {
            throw new RuntimeException("ERROR AL CREAR DIRECTORIO: " + e.getMessage());
        }
    }

    @Override
    public Solicitud crearSolicitud(SolicitudDTO dto) {
        int nuevoId = solicitudes.isEmpty() ? 1 : solicitudes.get(solicitudes.size() - 1).getId() + 1;
        Solicitud solicitud = new Solicitud(nuevoId, dto.getCliente(), dto.getEmail(), dto.getDescripcion(), dto.getEstado());
        solicitudes.add(solicitud);
        guardarEnArchivo();
        return solicitud;
    }

    @Override
    public List<Solicitud> listarSolicitudes() {
        return new ArrayList<>(solicitudes);
    }

    @Override
    public Solicitud obtenerSolicitudPorId(int id) {
        return solicitudes.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("SOLICITUD NO ENCONTRADA CON ID: " + id));
    }

    @Override
    public Solicitud actualizarSolicitud(int id, SolicitudDTO dto) {
        Solicitud solicitud = obtenerSolicitudPorId(id);
        solicitud.setCliente(dto.getCliente());
        solicitud.setEmail(dto.getEmail());
        solicitud.setDescripcion(dto.getDescripcion());
        solicitud.setEstado(dto.getEstado());
        guardarEnArchivo();
        return solicitud;
    }

    @Override
    public void eliminarSolicitud(int id) {
        Solicitud solicitud = obtenerSolicitudPorId(id);
        solicitudes.remove(solicitud);
        guardarEnArchivo();
    }

    private void guardarEnArchivo() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FILE_PATH))) {
            for (Solicitud s : solicitudes) {
                writer.write(s.getId() + ";" + s.getCliente() + ";" + s.getEmail() + ";" + s.getDescripcion() + ";" + s.getEstado().name());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("ERROR AL GUARDAR ARCHIVO: " + e.getMessage());
        }
    }

    private void cargarDesdeArchivo() {
        Path path = Paths.get(FILE_PATH);
        if (!Files.exists(path)) {
            System.out.println("ARCHIVO NO ENCONTRADO, SE CREARÁ UNO NUEVO: " + FILE_PATH);
            return;
        }
        try {
            List<String> lineas = Files.readAllLines(path);
            for (String linea : lineas) {
                String[] data = linea.split(";");
                if (data.length == 5) {
                    try {
                        solicitudes.add(new Solicitud(
                                Integer.parseInt(data[0]),
                                data[1],
                                data[2],
                                data[3],
                                EstadoSolicitud.valueOf(data[4])));
                    } catch (IllegalArgumentException e) {
                        System.out.println("ESTADO INVÁLIDO EN ARCHIVO: " + data[4]);
                    }
                }
            }
            System.out.println("SOLICITUDES CARGADAS DESDE ARCHIVO: " + solicitudes.size());
        } catch (IOException e) {
            System.out.println("ERROR AL CARGAR ARCHIVO: " + e.getMessage());
        }
    }
}