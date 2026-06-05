package br.com.codb.codb.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.codb.codb.dto.ProdutoRequestDto;
import br.com.codb.codb.dto.ProdutoResponseDto;
import br.com.codb.codb.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;
    
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponseDto criar(@RequestBody ProdutoRequestDto dto) {
        return produtoService.criarProduto(dto);
    }
    @GetMapping
    public List<ProdutoResponseDto> listarTodos() {
        return produtoService.listarTodos();
    }
    @GetMapping("/{id}")
    public ProdutoResponseDto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public ProdutoResponseDto atualizar(@PathVariable Long id, @RequestBody ProdutoRequestDto dto) {
        return produtoService.atualizarProduto(id, dto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        produtoService.deletarProduto(id);
    }
    @GetMapping("/teste")
    public String teste() {
        return "ok";
    }
}



   
