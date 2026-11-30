package com.fabribat.apiNomina.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fabribat.apiNomina.entities.rrhh.NomiRefCentrodecosto;
import com.fabribat.apiNomina.repositories.rrhh.NomiRefCentrodecostoRepository;

@Service
public class GeneralCentroCostoService {

    @Autowired
    private NomiRefCentrodecostoRepository centrodecostoRepo;

    public List<LinkedHashMap<String, Object>> obtenerTodosLosCentrosdecosto() {
        List<NomiRefCentrodecosto> centros = centrodecostoRepo.findAll();
        List<LinkedHashMap<String, Object>> lista = new ArrayList<>();

        for (NomiRefCentrodecosto c : centros) {
            LinkedHashMap<String, Object> item = new LinkedHashMap<>();
            item.put("codigo", c.getCodCentrodecosto());
            item.put("nombre", c.getNomCentrodecosto());
            item.put("estado", c.getEstCentrodecosto());
            item.put("descripcion", c.getDesCentrodecosto());
            item.put("codigoEmpresa", c.getCodEmpresa());
            item.put("codigoRegion", c.getCodRegion());
            lista.add(item);
        }
        return lista;
    }

    public Map<String, Object> obtenerCentrodecostoPorCodigo(String codigo) {
        Map<String, Object> item = new LinkedHashMap<>();
        Optional<NomiRefCentrodecosto> opt = centrodecostoRepo.findById(Short.parseShort(codigo));

        if (opt.isEmpty()) {
            item.put("error", "Centro de costo no encontrado con código " + codigo);
            return item;
        }

        NomiRefCentrodecosto c = opt.get();
        item.put("codigo", c.getCodCentrodecosto());
        item.put("nombre", c.getNomCentrodecosto());
        item.put("estado", c.getEstCentrodecosto());
        item.put("descripcion", c.getDesCentrodecosto());
        item.put("codigoEmpresa", c.getCodEmpresa());
        item.put("codigoRegion", c.getCodRegion());
        item.put("codigoCiudad", c.getCodCiudad());
        item.put("codigoDistribucion", c.getCodDistribucion());
        item.put("ideCentrodecosto", c.getIdeCentrodecosto());
        item.put("porCentrodecosto", c.getPorCentrodecosto());
        item.put("tipCentrodecosto", c.getTipCentrodecosto());
        return item;
    }
}