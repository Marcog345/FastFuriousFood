/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.marco.dev.fastfurious.controller;

import br.marco.dev.fastfurious.domain.model.CategoriaProduto;
import br.marco.dev.fastfurious.domain.model.Produto;
import br.marco.dev.fastfurious.domain.repository.ProdutoRepository;
import br.marco.dev.fastfurious.dto.ProdutoDTO;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author sesi3dib
 */
@RestController
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/produtos")
    public List<Produto> listas() {

        return produtoRepository.findAll();
    }

    @GetMapping("/produtos/{produtoID}")
    public ResponseEntity<ProdutoDTO> buscar(@Valid @PathVariable Long produtoID) {
        Optional<Produto> produto = produtoRepository.findById(produtoID);

        if (produto.isPresent()) {
            Produto produtoEncontrado = produto.get();

            // Criamos o DTO com os dados da base de dados
            ProdutoDTO dto = new ProdutoDTO(
                    produtoEncontrado.getId(),
                    produtoEncontrado.getNome(),
                    produtoEncontrado.getPreco(),
                    produtoEncontrado.getDescricao(),
                    produtoEncontrado.getCategoria()
            );

            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/produtos")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoDTO adicionar(@Valid @RequestBody ProdutoDTO produtoDTO) {

        Produto produtoParaGuardar = new Produto(produtoDTO);

        Produto produtoSalvo = produtoRepository.save(produtoParaGuardar);

        // Devolvemos o DTO (podemos até criar um construtor similar para o DTO depois)
        return new ProdutoDTO(
                produtoSalvo.getId(),
                produtoSalvo.getNome(),
                produtoSalvo.getPreco(),
                produtoSalvo.getDescricao(),
                produtoSalvo.getCategoria()
        );
    }

    @PutMapping("/produtos/{produtoID}")
    public ResponseEntity<ProdutoDTO> atualizar(@Valid @PathVariable Long produtoID,
            @RequestBody ProdutoDTO produtodto) {

        if (!produtoRepository.existsById(produtoID)) {
            return ResponseEntity.notFound().build();
        }

        // 1. Convertemos o DTO recebido para Entidade usando o seu construtor
        Produto produtoParaAtualizar = new Produto(produtodto);

        produtoParaAtualizar.setId(produtoID);

        Produto produtoAtualiza = produtoRepository.save(produtoParaAtualizar);

        return ResponseEntity.ok(new ProdutoDTO(
                produtoAtualiza.getId(),
                produtoAtualiza.getNome(),
                produtoAtualiza.getPreco(),
                produtoAtualiza.getDescricao(),
                produtoAtualiza.getCategoria()
        ));
    }

    @DeleteMapping("/produtos/{produtoID}")
    public ResponseEntity<Void> excluir(@Valid @PathVariable Long produtoID) {

        // 1. Verificamos se o produto existe antes de tentar apagar
        if (!produtoRepository.existsById(produtoID)) {
            return ResponseEntity.notFound().build();
        }

        // 2. Usamos o método padrão do Spring Data para deletar pelo ID
        produtoRepository.deleteById(produtoID);

        // 3. Retornamos 204 No Content (sucesso, mas sem corpo de resposta)
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cat/{categoria}")
public ResponseEntity<List<ProdutoDTO>> buscarPorCategoria(@PathVariable CategoriaProduto categoria) {
        List<Produto> produtos = produtoRepository.findByCategoria(categoria);

        if (produtos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Converte a lista de Produtos para uma lista de DTOs
        List<ProdutoDTO> produtosDTO = produtos.stream()
                .map(p -> new ProdutoDTO(p.getId(), p.getNome(), p.getPreco(), p.getDescricao(), p.getCategoria()))
                .toList();

        return ResponseEntity.ok(produtosDTO);
    }
}
