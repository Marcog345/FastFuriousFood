/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.marco.dev.fastfurious.domain.repository;

import br.marco.dev.fastfurious.domain.model.CategoriaProduto;
import br.marco.dev.fastfurious.domain.model.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author sesi3dia
 */
@Repository
public interface ProdutoRepository extends  JpaRepository<Produto, Long> {
    
    List<Produto> findByNome(String nome);
    List<Produto> findByNomeContaining(String nome);
    List<Produto> findByCategoria(String categoria);

    public List<Produto> findByCategoria(CategoriaProduto categoria);
    
}
