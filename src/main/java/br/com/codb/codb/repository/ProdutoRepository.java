package br.com.codb.codb.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.codb.codb.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Optional<Produto> findByDescricao(String descricao);
    
}
