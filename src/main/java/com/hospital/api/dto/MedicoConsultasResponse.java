package com.hospital.api.dto;

public record MedicoConsultasResponse(
        Long medicoId,
        String nome,
        String crm,
        String especialidade,
        Long totalConsultas
) {
}
