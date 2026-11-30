package com.fabribat.apiNomina.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabribat.apiNomina.entities.security.RefCargoAlt;
import com.fabribat.apiNomina.repositories.security.RefCargoRepositoryAlt;

@Service
public class GeneralCargoService {

    @Autowired
    private RefCargoRepositoryAlt cargoRepoAlt;

    public List<LinkedHashMap<String, Object>> obtenerTodosLosCargos() {
        List<RefCargoAlt> cargos = cargoRepoAlt.findByEstCargo("A");
        List<LinkedHashMap<String, Object>> lista = new ArrayList<>();

        for (RefCargoAlt c : cargos) {
            LinkedHashMap<String, Object> item = new LinkedHashMap<>();
            item.put("codigo", c.getCodCargo());
            item.put("nombre", c.getNomCargo());
            item.put("estado", c.getEstCargo());
            item.put("codigoDepartamento", c.getCodDepartamento());
            item.put("codigoNivel", c.getCodNivel());
            item.put("tipo", c.getTipCargo());
            item.put("valor", c.getValCargo());
            lista.add(item);
        }
        return lista;
    }

    public Map<String, Object> obtenerCargoPorCodigo(Long codigo) {
        Map<String, Object> item = new LinkedHashMap<>();
        Optional<RefCargoAlt> opt = cargoRepoAlt.findById(codigo.shortValue());

        if (opt.isEmpty()) {
            item.put("error", "Cargo no encontrado con código " + codigo);
            return item;
        }

        RefCargoAlt c = opt.get();
        item.put("codigo", c.getCodCargo());
        item.put("nombre", c.getNomCargo());
        item.put("estado", c.getEstCargo());
        item.put("codigoDepartamento", c.getCodDepartamento());
        item.put("codigoNivel", c.getCodNivel());
        item.put("codigoRiesgo", c.getCodRiescargo());
        item.put("codigoRol", c.getCodRol());
        item.put("codigoSectorial", c.getCodSectorial());
        item.put("codigoEmprcargo", c.getCodEmprcargo());
        item.put("conCargo", c.getConCargo());
        item.put("criCargo", c.getCriCargo());
        item.put("insCargo", c.getInsCargo());
        item.put("tipo", c.getTipCargo());
        item.put("tipoEmba", c.getTipEmbacargo());
        item.put("valor", c.getValCargo());
        return item;
    }
}