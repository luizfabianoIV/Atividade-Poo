package giovana.api_lombok.service;

import giovana.api_lombok.domain.Produto;
import giovana.api_lombok.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProdutoService {

    private final ProdutoRepository repository;

    public Produto salvar(Produto p) {
        log.info("Salvando produto {}", p.getNome());
        return repository.save(p);
    }

    public Produto buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public void deletar(String id) {
        repository.deleteById(id);
    }

    public Produto atualizar(String id, Produto novoProduto) {
    Produto existente = buscar(id); // reaproveita o método buscar()

    existente.setNome(novoProduto.getNome());
    existente.setPreco(novoProduto.getPreco());
    existente.setEstoque(novoProduto.getEstoque());

    return repository.save(existente);
}
}