/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.marco.dev.fastfurious.dto;

import java.util.List;

/**
 *
 * @author sesi3dia
 */
public class PedidoDTO {
   
    private String cpf;
    private String cliente;
    
    private List<ItemPedidoDTO> itens;

    public PedidoDTO() {
    }

    public PedidoDTO(String cpf, String cliente, List<ItemPedidoDTO> itens) {
        this.cpf = cpf;
        this.cliente = cliente;
        this.itens = itens;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<ItemPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoDTO> itens) {
        this.itens = itens;
    }
    
}
