package com.hospital.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.hospital.api.exception.RecursoNaoEncontradoException;
import com.hospital.api.model.Paciente;
import com.hospital.api.repository.PacienteRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    private PacienteService pacienteService;

    @BeforeEach
    void setUp() {
        pacienteService = new PacienteService(pacienteRepository);
    }

    @Test
    void deveCadastrarPaciente() {
        Paciente paciente = novoPaciente(null);
        Paciente salvo = novoPaciente(1L);
        when(pacienteRepository.save(paciente)).thenReturn(salvo);

        Paciente resultado = pacienteService.cadastrar(paciente);

        assertEquals(1L, resultado.getId());
        assertEquals("Joao Silva", resultado.getNome());
        verify(pacienteRepository).save(paciente);
    }

    @Test
    void deveBuscarPacientePorId() {
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(novoPaciente(1L)));

        Paciente resultado = pacienteService.buscarPorId(1L);

        assertEquals("Joao Silva", resultado.getNome());
        verify(pacienteRepository).findById(1L);
    }

    @Test
    void deveExcluirPaciente() {
        Paciente paciente = novoPaciente(1L);
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        pacienteService.remover(1L);

        verify(pacienteRepository).delete(paciente);
    }

    @Test
    void deveLancarExcecaoQuandoPacienteNaoExiste() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> pacienteService.buscarPorId(99L));
    }

    private Paciente novoPaciente(Long id) {
        return new Paciente(id, "Joao Silva", "12345678901",
                LocalDate.of(1985, 5, 10), "(11) 99999-1111");
    }
}
