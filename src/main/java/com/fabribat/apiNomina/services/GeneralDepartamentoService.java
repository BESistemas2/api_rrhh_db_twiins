package com.fabribat.apiNomina.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabribat.apiNomina.entities.security.RefDepartamentoAlt;
import com.fabribat.apiNomina.repositories.security.RefDepartamentoRepositoryAlt;

@Service
public class GeneralDepartamentoService {

    @Autowired
    private RefDepartamentoRepositoryAlt departamentoRepoAlt;

    public List<LinkedHashMap<String, Object>> obtenerTodosLosDepartamentos() {
        List<RefDepartamentoAlt> departamentos = departamentoRepoAlt.findByEstDepartamento("A");
        List<LinkedHashMap<String, Object>> lista = new ArrayList<>();

        for (RefDepartamentoAlt d : departamentos) {
            LinkedHashMap<String, Object> item = new LinkedHashMap<>();
            item.put("codigo", d.getCodDepartamento());
            item.put("nombre", d.getNomDepartamento());
            item.put("estado", d.getEstDepartamento());
            item.put("descripcion", d.getDesDepartamento());
            item.put("codigoEmpresa", d.getCodEmpresa());
            item.put("codigoArea", d.getCodArea());
            lista.add(item);
        }
        return lista;
    }

    public Map<String, Object> obtenerDepartamentoPorCodigo(String codigo) {
        Map<String, Object> item = new LinkedHashMap<>();
        Optional<RefDepartamentoAlt> opt = departamentoRepoAlt.findById(Short.parseShort(codigo));

        if (opt.isEmpty()) {
            item.put("error", "Departamento no encontrado con código " + codigo);
            return item;
        }

        RefDepartamentoAlt d = opt.get();
        item.put("codigo", d.getCodDepartamento());
        item.put("nombre", d.getNomDepartamento());
        item.put("estado", d.getEstDepartamento());
        item.put("descripcion", d.getDesDepartamento());
        item.put("codigoEmpresa", d.getCodEmpresa());
        item.put("codigoArea", d.getCodArea());
        item.put("ideDepartamento", d.getIdeDepartamento());
        item.put("objEspedepartamento", d.getObjEspedepartamento());
        item.put("objEstrdepartamento", d.getObjEstrdepartamento());
        item.put("orgDepartamento", d.getOrgDepartamento());
        item.put("priDepartamento", d.getPriDepartamento());
        item.put("resDepartamento", d.getResDepartamento());
        item.put("tipDepartamento", d.getTipDepartamento());
        item.put("usrGerentecost", d.getUsrGerentecost());
        item.put("usrGerentesier", d.getUsrGerentesier());
        return item;
    }
}