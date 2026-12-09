package com.presgo.backend.config;

import com.presgo.backend.model.Empresa;
import com.presgo.backend.model.EstadoObra;
import com.presgo.backend.model.Obra;
import com.presgo.backend.repository.EmpresaRepository;
import com.presgo.backend.repository.ObraRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatosDemoConfig {

    @Bean
    CommandLineRunner cargarDatosDemo(EmpresaRepository empresaRepository, ObraRepository obraRepository) {
        return args -> {
            if (empresaRepository.count() > 0) {
                return;
            }

            Empresa empresa = new Empresa();
            empresa.setNombre("Estudio Norte");
            empresa.setCif("B00000000");
            empresa.setDireccion("Calle Mayor 1, Madrid");
            empresaRepository.save(empresa);

            Obra obra1 = new Obra();
            obra1.setNombre("Reforma Olivar 12");
            obra1.setCliente("Clara Ruiz");
            obra1.setDireccion("C. del Olivar, 12");
            obra1.setCiudad("Madrid");
            obra1.setEstado(EstadoObra.EN_EJECUCION);
            obra1.setEmpresa(empresa);
            obraRepository.save(obra1);

            Obra obra2 = new Obra();
            obra2.setNombre("Vivienda Alameda");
            obra2.setCliente("Javier Soto");
            obra2.setDireccion("P.º de la Alameda, 7");
            obra2.setCiudad("Madrid");
            obra2.setEstado(EstadoObra.BORRADOR);
            obra2.setEmpresa(empresa);
            obraRepository.save(obra2);
        };
    }
}
