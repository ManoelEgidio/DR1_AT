package com.hospital.api.repository;

import com.hospital.api.dto.MedicoConsultasResponse;
import com.hospital.api.model.Consulta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    long countByMedicoId(Long medicoId);

    @Query("""
            select new com.hospital.api.dto.MedicoConsultasResponse(
                m.id, m.nome, m.crm, m.especialidade, count(c.id)
            )
            from Consulta c
            join c.medico m
            group by m.id, m.nome, m.crm, m.especialidade
            order by count(c.id) desc
            """)
    List<MedicoConsultasResponse> buscarMedicosPorQuantidadeDeConsultas();
}
