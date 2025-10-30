package com.login.exemplo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.login.exemplo.entity.Produto;
import com.login.exemplo.repositories.ProdutoRepository;

@RestController
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Criar produto
    @PostMapping("/produto/cadastro")
    public ResponseEntity<Produto> saveProduto(@RequestBody Produto prod) {
        Produto produto = new Produto(prod.getName(), prod.getPreco(), prod.getQuantidade());
        produtoRepository.save(produto);
        return ResponseEntity.ok(produto);
    }

    // Listar todos os produtos
    @GetMapping("/produtos")
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    // Buscar produto por ID
    @GetMapping("/produto/{id}")
    public ResponseEntity<Produto> produtoPorId(@PathVariable int id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                                                     .body(null));
    }

    // Deletar produto por ID
    @DeleteMapping("/produto/{id}")
    public ResponseEntity<String> deletar(@PathVariable int id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return ResponseEntity.ok("Excluído com sucesso!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Esse ID não existe");
        }
    }

    // Atualizar produto por ID
    @PutMapping("/produto/{id}")
    public ResponseEntity<?> atualizar(@PathVariable int id, @RequestBody Produto novoProduto) {
        Optional<Produto> produtoExistente = produtoRepository.findById(id);

        if (produtoExistente.isPresent()) {
            Produto produto = produtoExistente.get();
           
            produto.setQuantidade(novoProduto.getQuantidade());

            produtoRepository.save(produto);
            return ResponseEntity.ok(produto);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Esse ID não existe");
        }
    }
}
