package br.com.andrebottari.cadastrosuarios.infrastructure.entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.andrebottari.cadastrosuarios.infrastructure.entity.Endereco;
@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
    
}
