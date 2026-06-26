package com.hospital.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.hospital.api.model.Medico;
import com.hospital.api.repository.ConsultaRepository;
import com.hospital.api.repository.MedicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @Mock
    private ConsultaRepository consultaRepository;

    private MedicoService medicoService;

    @BeforeEach
    void setUp() {
        medicoService = new MedicoService(medicoRepository, consultaRepository);
    }

    @Test
    void deveCadastrarMedico() {
        Medico medico = new Medico(null, "Dra. Ana Costa", "CRM-1002", "Ortopedista");
        Medico salvo = new Medico(1L, "Dra. Ana Costa", "CRM-1002", "Ortopedista");
        when(medicoRepository.save(medico)).thenReturn(salvo);

        Medico resultado = medicoService.cadastrar(medico);

        assertEquals(1L, resultado.getId());
        assertEquals("Ortopedista", resultado.getEspecialidade());
        verify(medicoRepository).save(medico);
    }
}
