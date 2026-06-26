package com.hospital.api.service;

import com.hospital.api.dto.ConsultaRequest;
import com.hospital.api.dto.ConsultaResponse;
import com.hospital.api.exception.RecursoNaoEncontradoException;
import com.hospital.api.model.Consulta;
import com.hospital.api.model.Medico;
import com.hospital.api.model.Paciente;
import com.hospital.api.repository.ConsultaRepository;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    @Transactional
    public ConsultaResponse cadastrar(ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Paciente nao encontrado"));
        Medico medico = medicoRepository.findById(request.medicoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medico nao encontrado"));

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(request.dataConsulta());
        consulta.setObservacoes(request.observacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        return toResponse(consultaRepository.save(consulta));
    }

    private ConsultaResponse toResponse(Consulta consulta) {
        return new ConsultaResponse(
                consulta.getId(),
                consulta.getDataConsulta(),
                consulta.getObservacoes(),
                consulta.getPaciente().getId(),
                consulta.getPaciente().getNome(),
                consulta.getMedico().getId(),
                consulta.getMedico().getNome()
        );
    }
}
