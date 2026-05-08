/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.marco.dev.fastfurious.dto;

/**
 *
 * @author sesi3dia
 */
public class ItemPedidoDTO {
    
    private Long produtoId; // Só precisamos saber o ID do produto que o cliente quer
    private Double quantidade;
    private String obs;
    
    public ItemPedidoDTO(){
        
    }

    public ItemPedidoDTO(Long produtoId, Double quantidade, String obs) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.obs = obs;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Double quantidade) {
        this.quantidade = quantidade;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }
    
}
