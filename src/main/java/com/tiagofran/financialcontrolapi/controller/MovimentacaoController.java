package com.tiagofran.financialcontrolapi.controller;

import com.tiagofran.financialcontrolapi.dto.MovimentacaoRequestDTO;
import com.tiagofran.financialcontrolapi.dto.MovimentacaoResponseDTO;
import com.tiagofran.financialcontrolapi.entity.Movimentacao;
import com.tiagofran.financialcontrolapi.service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    private MovimentacaoResponseDTO converterParaDTO(Movimentacao movimentacao) {
        return new MovimentacaoResponseDTO(movimentacao.getId(),movimentacao.getDescricao(),movimentacao.getValor(),movimentacao.getData(),movimentacao.getTipo());
    }

    @PostMapping("/contas/{contaId}/movimentacoes")
    public ResponseEntity<MovimentacaoResponseDTO> criar(@PathVariable Long contaId, @Valid @RequestBody MovimentacaoRequestDTO dto) {

        Movimentacao movimentacao = new Movimentacao();

        movimentacao.setDescricao(dto.descricao());
        movimentacao.setValor(dto.valor());
        movimentacao.setTipo(dto.tipo());

        Movimentacao movimentacaoSalva = movimentacaoService.criarMovimentacao(contaId, movimentacao);

        return ResponseEntity.status(HttpStatus.CREATED).body(converterParaDTO(movimentacaoSalva));
    }

    @GetMapping("/movimentacoes")
    public List<MovimentacaoResponseDTO> listar(){

        List<Movimentacao> movimentos = movimentacaoService.listar();

        List<MovimentacaoResponseDTO> movimentacoesDTO = new ArrayList<>();

        for (Movimentacao movimentacao : movimentos) {
            movimentacoesDTO.add(converterParaDTO(movimentacao));
        }

        return movimentacoesDTO;
    }

    @GetMapping("/movimentacoes/{id}")
    public ResponseEntity<MovimentacaoResponseDTO> buscarPorId(@PathVariable Long id){

        Optional<Movimentacao> movimentacao = movimentacaoService.buscarPorId(id);

        if(movimentacao.isPresent()){
            return ResponseEntity.ok(converterParaDTO(movimentacao.get()));
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/contas/{contaId}/movimentacoes")
    public List<MovimentacaoResponseDTO> buscarPorConta(@PathVariable Long contaId){

        List<Movimentacao> movimentos = movimentacaoService.listarPorConta(contaId);

        List<MovimentacaoResponseDTO> movimentacoesDTO = new ArrayList<>();

        for (Movimentacao movimentacao : movimentos) {
            movimentacoesDTO.add(converterParaDTO(movimentacao));
        }

        return movimentacoesDTO;
    }
}
