/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.marco.dev.fastfurious.controller;

import br.marco.dev.fastfurious.domain.model.Pedido;
import br.marco.dev.fastfurious.domain.model.StatusPedido;
import br.marco.dev.fastfurious.dto.PedidoDTO;
import br.marco.dev.fastfurious.service.PedidoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author sesi3dib
 */
@RestController
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Pedido> fazerPedido(@RequestBody PedidoDTO pedidoDTO) {
        // Chama o nosso Service que faz toda a mágica de calcular e salvar
        Pedido novoPedido = pedidoService.realizarPedido(pedidoDTO);

        // Retorna o status 201 (Created) e os dados do pedido salvo
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos() {
        List<Pedido> pedidos = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Pedido>> listarPorStatus(@PathVariable StatusPedido status) {
        List<Pedido> pedidos = pedidoService.listarPorStatus(status);
        return ResponseEntity.ok(pedidos);
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id, @PathVariable StatusPedido status) {
        Pedido pedidoAtualizado = pedidoService.atualizarStatus(id, status);
        return ResponseEntity.ok(pedidoAtualizado);
    }

    // Rota para ver os detalhes de um pedido específico
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Pedido> cancelarPedido(@PathVariable Long id) {
        // Aproveitamos o método que já criamos para alterar o status!
        Pedido pedidoCancelado = pedidoService.atualizarStatus(id, StatusPedido.CANCELADO);
        return ResponseEntity.ok(pedidoCancelado);
    }
}
