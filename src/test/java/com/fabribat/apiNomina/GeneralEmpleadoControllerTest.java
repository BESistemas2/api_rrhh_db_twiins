package com.fabribat.apiNomina;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.LinkedHashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fabribat.apiNomina.controllers.GeneralEmpleadoController;
import com.fabribat.apiNomina.services.GeneralEmpleadoService;

@ExtendWith(MockitoExtension.class)
public class GeneralEmpleadoControllerTest {

    private static final String BASE_URL = "/api/v1/general";

    private MockMvc mockMvc;

    @Mock
    private GeneralEmpleadoService empleadoGeneralService;

    @InjectMocks
    private GeneralEmpleadoController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getTodosLosColaboradores_Success() throws Exception {
        LinkedHashMap<String, Object> emp = new LinkedHashMap<>();
        emp.put("apellidos", "Perez");
        emp.put("cedula", "1712345678");
        emp.put("nombres", "Juan");
        emp.put("puesto", "1000");
        emp.put("correo", "juan.perez@fabribat.com");
        emp.put("departamento", "1");
        emp.put("centro_costo", "10");
        emp.put("status", "A");

        when(empleadoGeneralService.obtenerTodosLosEmpleados()).thenReturn(List.of(emp));

        mockMvc.perform(get(BASE_URL + "/colaboradores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cedula").value("1712345678"))
                .andExpect(jsonPath("$[0].status").value("A"));
    }

    @Test
    void getColaboradorPorCedula_Success() throws Exception {
        LinkedHashMap<String, Object> emp = new LinkedHashMap<>();
        emp.put("cedula", "1712345678");
        emp.put("nombres", "Juan");
        emp.put("apellidos", "Perez");

        when(empleadoGeneralService.obtenerEmpleadoPorCedula("1712345678")).thenReturn(emp);

        mockMvc.perform(get(BASE_URL + "/colaborador/1712345678"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombres").value("Juan"));
    }

    @Test
    void getColaboradorPorCedula_NotFound() throws Exception {
        LinkedHashMap<String, Object> err = new LinkedHashMap<>();
        err.put("error", "No existe un empleado activo con la cédula 0000000000");

        when(empleadoGeneralService.obtenerEmpleadoPorCedula("0000000000")).thenReturn(err);

        mockMvc.perform(get(BASE_URL + "/colaborador/0000000000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }
}