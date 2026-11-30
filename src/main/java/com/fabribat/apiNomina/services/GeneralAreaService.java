package com.fabribat.apiNomina.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabribat.apiNomina.entities.security.RefAreaAlt;
import com.fabribat.apiNomina.repositories.security.RefAreaRepositoryAlt;

@Service
public class GeneralAreaService {

    @Autowired
    private RefAreaRepositoryAlt areaRepoAlt;

    public List<LinkedHashMap<String, Object>> obtenerTodasLasAreas() {
        List<RefAreaAlt> areas = areaRepoAlt.findByEstArea("A");
        List<LinkedHashMap<String, Object>> lista = new ArrayList<>();

        for (RefAreaAlt a : areas) {
            LinkedHashMap<String, Object> item = new LinkedHashMap<>();
            item.put("codigo", a.getCodArea());
            item.put("nombre", a.getNomArea());
            item.put("estado", a.getEstArea());
            item.put("ideArea", a.getIdeArea());
            item.put("codigoEmpresa", a.getCodEmpresa());
            lista.add(item);
        }
        return lista;
    }

    public Map<String, Object> obtenerAreaPorCodigo(Short codigo) {
        Map<String, Object> item = new LinkedHashMap<>();
        Optional<RefAreaAlt> opt = areaRepoAlt.findById(codigo);

        if (opt.isEmpty()) {
            item.put("error", "Área no encontrada con código " + codigo);
            return item;
        }

        RefAreaAlt a = opt.get();
        item.put("codigo", a.getCodArea());
        item.put("nombre", a.getNomArea());
        item.put("estado", a.getEstArea());
        item.put("ideArea", a.getIdeArea());
        item.put("tipoArea", a.getTipArea());
        item.put("usrGerente", a.getUsrGerente());
        item.put("codigoEmpresa", a.getCodEmpresa());
        return item;
    }
}