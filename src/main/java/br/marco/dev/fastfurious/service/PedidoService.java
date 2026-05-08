/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.marco.dev.fastfurious.service;

import br.marco.dev.fastfurious.domain.model.ItemPedido;
import br.marco.dev.fastfurious.domain.model.Pedido;
import br.marco.dev.fastfurious.domain.model.Produto;
import br.marco.dev.fastfurious.domain.model.StatusPedido;
import br.marco.dev.fastfurious.domain.repository.ItemPedidoRepository;
import br.marco.dev.fastfurious.domain.repository.PedidoRepository;
import br.marco.dev.fastfurious.domain.repository.ProdutoRepository;
import br.marco.dev.fastfurious.dto.ItemPedidoDTO;
import br.marco.dev.fastfurious.dto.PedidoDTO;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author sesi3dia
 */
@Service
public class PedidoService {
    
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

@Transactional 
    public Pedido realizarPedido(PedidoDTO dto) {
        
        // 1. Cria o Pedido principal
        Pedido pedido = new Pedido();
        pedido.setCpf(dto.getCpf());
        pedido.setCliente(dto.getCliente());
        pedido.setStatus(StatusPedido.ABERTO); 
        pedido.setValorTotal(0.0);
        // Começa com zero
        
        pedido.setDataHoraCriacao(LocalDateTime.now());
        
        pedido = pedidoRepository.save(pedido); // Salva para gerar o ID

        double totalDoPedido = 0.0; // Variável que vai acumular a conta

        // 2. Percorre a lista de itens
        for (ItemPedidoDTO itemDto : dto.getItens()) {
            
            Produto produto = produtoRepository.findById(itemDto.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado: " + itemDto.getProdutoId()));

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido); 
            item.setProduto(produto); 
            item.setQuantidade(itemDto.getQuantidade());
            item.setObs(itemDto.getObs());
            
            // Pega o valor unitário convertendo de String para Double
            double valorUn = Double.parseDouble(produto.getPreco());
            item.setValorUnitario(valorUn);

            itemPedidoRepository.save(item);

            // A MÁGICA ACONTECE AQUI: Soma (Valor Unitário * Quantidade) no total
            totalDoPedido += (valorUn * item.getQuantidade());
        }

        // 3. Atualiza o pedido com o valor final da conta e salva novamente
        pedido.setValorTotal(totalDoPedido);
        return pedidoRepository.save(pedido);
    }
    // Método para buscar todos os pedidos no banco
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }
    public List<Pedido> listarPorStatus(StatusPedido status) {
        return pedidoRepository.findByStatus(status);
    }
    // Método para mudar o status de um pedido existente
    public Pedido atualizarStatus(Long id, StatusPedido novoStatus) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado: " + id));
        
        pedido.setStatus(novoStatus);
        return pedidoRepository.save(pedido);
    }
    // Método para buscar um único pedido pelo ID
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com o ID: " + id));
    }
}

