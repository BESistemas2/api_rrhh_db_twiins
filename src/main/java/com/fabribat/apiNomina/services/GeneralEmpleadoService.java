package com.fabribat.apiNomina.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabribat.apiNomina.entities.rrhh.NomiRelUsuariocentrocosto;
import com.fabribat.apiNomina.entities.rrhh.RefUsuario;
import com.fabribat.apiNomina.repositories.rrhh.NomiRelUsuariocentrocostoRepository;
import com.fabribat.apiNomina.repositories.rrhh.RefUsuarioRepository;

@Service
public class GeneralEmpleadoService {

    private static final Logger log = LoggerFactory.getLogger(GeneralEmpleadoService.class);

    @Autowired
    private RefUsuarioRepository usuarioRepo;

    @Autowired
    private NomiRelUsuariocentrocostoRepository nomiRelUsuariocentrocostoRepo;

    @Autowired
    private SsoDepartamentoSyncService deptoSyncService;

    private Map<String, Object> buildEmpleadoPayload(RefUsuario usuario, NomiRelUsuariocentrocosto centroCosto) {
        Map<String, Object> payload = new LinkedHashMap<>();

        payload.put("apellidos", usuario.getApeUsuario() != null ? usuario.getApeUsuario() : "");
        payload.put("cedula", usuario.getCedUsuario() != null ? usuario.getCedUsuario() : "");
        payload.put("nombres", usuario.getNomUsuario() != null ? usuario.getNomUsuario() : "");

        if (usuario.getCodCargentiexte() == null || "-1".equals(usuario.getCodCargentiexte().toString())) {
            payload.put("puesto", "1000");
        } else {
            payload.put("puesto", usuario.getCodCargentiexte().toString());
        }

        payload.put("correo", usuario.getEmaUsuario() != null ? usuario.getEmaUsuario() : "");

        String codAreaVal = deptoSyncService.obtenerCodAreaDesdeDepartamento(usuario.getCodDepartamento());
        payload.put("departamento", codAreaVal != null ? codAreaVal : "");

        // Ajustar el getter según el nombre real del campo en NomiRelUsuariocentrocosto
        payload.put("centro_costo",
                centroCosto != null && centroCosto.getCodCentrocosto() != null
                        ? centroCosto.getCodCentrocosto().toString()
                        : "");

        payload.put("status", usuario.getEstUsuario() != null ? usuario.getEstUsuario() : "A");

        return payload;
    }

    public Map<String, Object> obtenerEmpleadoPorCedula(String cedula) {
        Optional<RefUsuario> usuarioOpt = usuarioRepo.findFirstByCedUsuarioAndEstUsuario(cedula, "A");

        if (usuarioOpt.isEmpty()) {
            Map<String, Object> errorPayload = new LinkedHashMap<>();
            errorPayload.put("error", "No existe un empleado activo con la cédula " + cedula);
            return errorPayload;
        }

        RefUsuario usuario = usuarioOpt.get();
        NomiRelUsuariocentrocosto centroCosto = nomiRelUsuariocentrocostoRepo
                .findFirstByUsrUsuario(usuario.getUsrUsuario())
                .orElse(null);

        return buildEmpleadoPayload(usuario, centroCosto);
    }

    public List<Map<String, Object>> obtenerTodosLosEmpleados() {
        List<RefUsuario> activos = usuarioRepo.findByEstUsuario("A");
        List<Map<String, Object>> listaPayloads = new ArrayList<>();

        for (RefUsuario u : activos) {
            try {
                NomiRelUsuariocentrocosto centroCosto = nomiRelUsuariocentrocostoRepo
                        .findFirstByUsrUsuario(u.getUsrUsuario())
                        .orElse(null);
                listaPayloads.add(buildEmpleadoPayload(u, centroCosto));
            } catch (Exception e) {
                log.error("Error procesando empleado con cédula {}: {}", u.getCedUsuario(), e.getMessage(), e);
            }
        }

        return listaPayloads;
    }
}