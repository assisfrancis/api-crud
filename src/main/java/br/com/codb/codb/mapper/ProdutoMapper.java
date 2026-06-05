package br.com.codb.codb.mapper;
import br.com.codb.codb.dto.ProdutoRequestDto;
import br.com.codb.codb.dto.ProdutoResponseDto;
import br.com.codb.codb.entity.Produto;

public class ProdutoMapper {  // Converte Produto -> ProdutoResponseDto
    public static ProdutoResponseDto toResponseDto(Produto produto) {
        if (produto == null) return null;
        return new ProdutoResponseDto(
                produto.getId(),
                produto.getSku(),
                produto.getDescricao(),
                produto.getQuantidade(),
                produto.getValorUnitario(),
                produto.getValorTotal()
        );
    } // Converte ProdutoRequestDto -> Produto
    public static Produto toEntity(ProdutoRequestDto dto) {
        if (dto == null) return null;
        Produto produto = new Produto();
        produto.setSku(dto.sku());
        produto.setDescricao(dto.descricao());
        produto.setQuantidade(dto.quantidade());
        produto.setValorUnitario(dto.valorUnitario());
        // Não setar valorTotal aqui, será calculado no Service
        return produto;
    }
}