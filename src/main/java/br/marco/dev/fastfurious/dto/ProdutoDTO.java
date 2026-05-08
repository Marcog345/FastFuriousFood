/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.marco.dev.fastfurious.dto;
import br.marco.dev.fastfurious.domain.model.CategoriaProduto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author sesi3dia
 */
public record ProdutoDTO(Long id, @NotBlank String nome, @NotBlank String preco, @NotBlank String descricao, @NotNull(message="Categoria é obrigatória") CategoriaProduto categoria) {

}
