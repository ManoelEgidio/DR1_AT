package com.hospital.api;

import com.hospital.api.model.Medico;
import com.hospital.api.model.Paciente;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.repository.PacienteRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!test")
public class DataInitializer {

    @Bean
    CommandLineRunner inserirDadosIniciais(MedicoRepository medicoRepository,
                                           PacienteRepository pacienteRepository) {
        return args -> {
            if (medicoRepository.count() == 0) {
                medicoRepository.save(new Medico(null, "Dr. Carlos Lima", "CRM-1001", "Cardiologista"));
                medicoRepository.save(new Medico(null, "Dra. Ana Costa", "CRM-1002", "Ortopedista"));
            }

            if (pacienteRepository.count() == 0) {
                pacienteRepository.save(new Paciente(null, "Joao Silva", "12345678901",
                        LocalDate.of(1985, 5, 10), "(11) 99999-1111"));
                pacienteRepository.save(new Paciente(null, "Maria Oliveira", "98765432100",
                        LocalDate.of(1990, 8, 20), "(11) 99999-2222"));
            }
        };
    }
}
