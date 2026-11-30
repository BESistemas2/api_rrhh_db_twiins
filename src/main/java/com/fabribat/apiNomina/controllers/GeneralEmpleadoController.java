package com.fabribat.apiNomina.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fabribat.apiNomina.services.GeneralAreaService;
import com.fabribat.apiNomina.services.GeneralCargoService;
import com.fabribat.apiNomina.services.GeneralCentroCostoService;
import com.fabribat.apiNomina.services.GeneralDepartamentoService;
import com.fabribat.apiNomina.services.GeneralEmpleadoService;

@RestController
@RequestMapping("/api/v1/general")
public class GeneralEmpleadoController {

	@Autowired
	private GeneralEmpleadoService empleadoGeneralService;

	@Autowired
	private GeneralAreaService areaService;

	@Autowired
	private GeneralCargoService cargoService;

	@Autowired
	private GeneralCentroCostoService centroCostoService;

	@Autowired
	private GeneralDepartamentoService departamentoService;

	// =========================================================================
	// COLABORADORES
	// =========================================================================
	@GetMapping("/colaboradores")
	public ResponseEntity<?> getTodosLosColaboradores() {
		var response = empleadoGeneralService.obtenerTodosLosEmpleados();
		return ResponseEntity.ok(response);
	}

	@GetMapping("/colaborador/{cedula}")
	public ResponseEntity<?> getColaboradorPorCedula(@PathVariable String cedula) {
		Map<String, Object> response = empleadoGeneralService.obtenerEmpleadoPorCedula(cedula);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}

	// =========================================================================
	// ÁREAS
	// =========================================================================
	@GetMapping("/areas")
	public ResponseEntity<?> getTodasLasAreas() {
		var response = areaService.obtenerTodasLasAreas();
		return ResponseEntity.ok(response);
	}

	@GetMapping("/area/{codigo}")
	public ResponseEntity<?> getAreaPorCodigo(@PathVariable Short codigo) {
		Map<String, Object> response = areaService.obtenerAreaPorCodigo(codigo);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}

	// =========================================================================
	// CARGOS
	// =========================================================================
	@GetMapping("/cargos")
	public ResponseEntity<?> getTodosLosCargos() {
		var response = cargoService.obtenerTodosLosCargos();
		return ResponseEntity.ok(response);
	}

	@GetMapping("/cargo/{codigo}")
	public ResponseEntity<?> getCargoPorCodigo(@PathVariable Long codigo) {
		Map<String, Object> response = cargoService.obtenerCargoPorCodigo(codigo);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}

	// =========================================================================
	// CENTROS DE COSTO
	// =========================================================================
	@GetMapping("/centrosdecosto")
	public ResponseEntity<?> getTodosLosCentrosdecosto() {
		var response = centroCostoService.obtenerTodosLosCentrosdecosto();
		return ResponseEntity.ok(response);
	}

	@GetMapping("/centrodecosto/{codigo}")
	public ResponseEntity<?> getCentrodecostoPorCodigo(@PathVariable String codigo) {
		Map<String, Object> response = centroCostoService.obtenerCentrodecostoPorCodigo(codigo);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}

	// =========================================================================
	// DEPARTAMENTOS
	// =========================================================================
	@GetMapping("/departamentos")
	public ResponseEntity<?> getTodosLosDepartamentos() {
		var response = departamentoService.obtenerTodosLosDepartamentos();
		return ResponseEntity.ok(response);
	}

	@GetMapping("/departamento/{codigo}")
	public ResponseEntity<?> getDepartamentoPorCodigo(@PathVariable String codigo) {
		Map<String, Object> response = departamentoService.obtenerDepartamentoPorCodigo(codigo);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}
}