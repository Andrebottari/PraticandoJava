package br.com.andrebottari.cadastrosuarios.infrastructure.entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.andrebottari.cadastrosuarios.infrastructure.entity.Telefone;
@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long>{
    
}
