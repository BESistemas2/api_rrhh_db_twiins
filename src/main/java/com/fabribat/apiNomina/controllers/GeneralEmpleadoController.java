package com.fabribat.apiNomina.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fabribat.apiNomina.services.GeneralEmpleadoService;

@RestController
@RequestMapping("/api/v1/general")
public class GeneralEmpleadoController {

	@Autowired
	private GeneralEmpleadoService empleadoGeneralService;

	// Obtener la lista completa de empleados con el formato simplificado
	@GetMapping("/colaboradores")
	public ResponseEntity<?> getTodosLosColaboradores() {
		var response = empleadoGeneralService.obtenerTodosLosEmpleados();
		return ResponseEntity.ok(response);
	}

	// Obtener la información simplificada de un solo empleado por su cédula
	@GetMapping("/colaborador/{cedula}")
	public ResponseEntity<?> getColaboradorPorCedula(@PathVariable String cedula) {
		Map<String, Object> response = empleadoGeneralService.obtenerEmpleadoPorCedula(cedula);

		if (response.containsKey("error")) {
			return ResponseEntity.status(404).body(response);
		}

		return ResponseEntity.ok(response);
	}
}