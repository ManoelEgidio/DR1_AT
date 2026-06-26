package com.hospital.api.service;

import com.hospital.api.dto.MedicoConsultasResponse;
import com.hospital.api.model.Medico;
import com.hospital.api.repository.ConsultaRepository;
import com.hospital.api.repository.MedicoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;
    private final ConsultaRepository consultaRepository;

    public MedicoService(MedicoRepository medicoRepository, ConsultaRepository consultaRepository) {
        this.medicoRepository = medicoRepository;
        this.consultaRepository = consultaRepository;
    }

    @Transactional
    public Medico cadastrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Transactional(readOnly = true)
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<MedicoConsultasResponse> listarRankingPorConsultas() {
        return consultaRepository.buscarMedicosPorQuantidadeDeConsultas();
    }
}
