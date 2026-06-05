package br.com.codb.codb.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import br.com.codb.codb.dto.ProdutoRequestDto;
import br.com.codb.codb.dto.ProdutoResponseDto;
import br.com.codb.codb.entity.Produto;
import br.com.codb.codb.mapper.ProdutoMapper;
import br.com.codb.codb.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }    
    private BigDecimal calcularValorTotal(Long quantidade, BigDecimal valorUnitario) {
    if (quantidade == null || valorUnitario == null) {
        return BigDecimal.ZERO;
    }
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
    public ProdutoResponseDto criarProduto(ProdutoRequestDto dto) {
      //  BigDecimal valorTotal = dto.valorUnitario().multiply(BigDecimal.valueOf(dto.quantidade()));
        Produto produto = new Produto();
        produto.setSku(dto.sku());
        produto.setDescricao(dto.descricao());
        produto.setQuantidade(dto.quantidade());
        produto.setValorUnitario(dto.valorUnitario());
        produto.setValorTotal(calcularValorTotal(dto.quantidade(), dto.valorUnitario()));

        Produto salvo = produtoRepository.save(produto);
        return new ProdutoResponseDto(
                salvo.getId(),
                salvo.getSku(),
                salvo.getDescricao(),
                salvo.getQuantidade(),
                salvo.getValorUnitario(),
                salvo.getValorTotal()
        );
    }
    public List<ProdutoResponseDto> listarTodos() {
        return produtoRepository.findAll()
                .stream()
                .map(p -> new ProdutoResponseDto(
                        p.getId(),
                        p.getSku(),
                        p.getDescricao(),
                        p.getQuantidade(),
                        p.getValorUnitario(),
                        p.getValorTotal()
                ))
                .toList();
    }
    public ProdutoResponseDto buscarPorId(Long id) {
        Produto p = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return new ProdutoResponseDto(
                p.getId(),
                p.getSku(),
                p.getDescricao(),
                p.getQuantidade(),
                p.getValorUnitario(),
                p.getValorTotal()
        );
    }
    public ProdutoResponseDto atualizarProduto(Long id, ProdutoRequestDto dto) {
        Produto p = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        p.setSku(dto.sku());
        p.setDescricao(dto.descricao());
        p.setQuantidade(dto.quantidade());
        p.setValorUnitario(dto.valorUnitario());
       // p.setValorTotal(dto.valorUnitario().multiply(BigDecimal.valueOf(dto.quantidade())));
        p.setValorTotal(calcularValorTotal(dto.quantidade(), dto.valorUnitario()));
        
        Produto atualizado = produtoRepository.save(p);
        return ProdutoMapper.toResponseDto(atualizado);
        /*
        return new ProdutoResponseDto(
                atualizado.getId(),
                atualizado.getSku(),
                atualizado.getDescricao(),
                atualizado.getQuantidade(),
                atualizado.getValorUnitario(),
                atualizado.getValorTotal()
        );*/
    }
    public void deletarProduto(Long id) {
        Produto p = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produtoRepository.delete(p);
    }
}
 
/*
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
/*
    private BigDecimal calcularValorTotal(Long quantidade, BigDecimal valorUnitario) {
     return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

     // CREATE  para calcular o valor toral
    public ProdutoResponseDto criarProduto(ProdutoRequestDto dto) {

        BigDecimal valorTotal = calcularValorTotal(
                dto.quantidade(),
                dto.valorUnitario()
        );

        Produto produto = new Produto();
        produto.setSku(dto.sku());
        produto.setDescricao(dto.descricao());
        produto.setQuantidade(dto.quantidade());
        produto.setValorUnitario(dto.valorUnitario());
        produto.setValorTotal(valorTotal);

        Produto salvo = produtoRepository.save(produto);
        return ProdutoMapper.toResponseDto(salvo);
    }
    
    // CREATE
    public Produto criarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    // READ - listar todos
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // READ - buscar por id
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    // UPDATE
    public Produto atualizarProduto(Long id, Produto updateProduto) {
        Produto produto = buscarPorId(id);

        produto.setSku(updateProduto.getSku());
        produto.setDescricao(updateProduto.getDescricao());
        produto.setQuantidade(updateProduto.getQuantidade());
        produto.setValorUnitario(updateProduto.getValorUnitario());
        produto.setValorTotal(updateProduto.getValorTotal());

        return produtoRepository.save(produto);
    }

    // DELETE
    public void deletarProduto(Long id) {
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }
}
*/

/*
@Service
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;

   public ProdutoService(ProdutoRepository produtoRepository){
     this.produtoRepository = produtoRepository; 
   }

   
   public Produto creaProduto(Produto produto){
        Produto novoproduto = new Produto();
        novoproduto.setId(produto.getId());
        novoproduto.setDescricao(produto.getDescricao());
        novoproduto.setSku(produto.getSku());
        novoproduto.setQuantidade(produto.getQuantidade());
        novoproduto.setValorUnitario(produto.getValorUnitario());
        novoproduto.setValorTotal(produto.getValorTotal());

        return this.produtoRepository.save(novoproduto);

   }
 public Produto atualizarProduto(Long id, Produto updateProduto) {
    try {
        return produtoRepository.findById(id)
            .map(produto -> {
                produto.setSku(updateProduto.getSku());
                produto.setDescricao(updateProduto.getDescricao());
                produto.setQuantidade(updateProduto.getQuantidade());
                produto.setValorUnitario(updateProduto.getValorUnitario());
                produto.setValorTotal(updateProduto.getValorTotal());
                return produtoRepository.save(produto);
            })
            .orElseThrow(() -> new RuntimeException("Product not found"));
    } catch (Exception e) {
        throw new RuntimeException("Erro ao atualizar produto", e);
    }
}

    @GetMapping("/produtos")
   public List<Produto> findAllProsuto(){
      return produtoRepository.findAll();
   }
   public boolean deletar(Long id){
    if(id <= 0){
        return false;
    }else{
       produtoRepository.deleteById(id);
    }
    return true;
   }
}
*/