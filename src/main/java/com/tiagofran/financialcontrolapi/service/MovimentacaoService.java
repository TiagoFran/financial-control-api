package com.tiagofran.financialcontrolapi.service;

import com.tiagofran.financialcontrolapi.entity.Conta;
import com.tiagofran.financialcontrolapi.entity.Movimentacao;
import com.tiagofran.financialcontrolapi.entity.TipoMovimentacao;
import com.tiagofran.financialcontrolapi.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ContaService contaService;
    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository, ContaService contaService) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.contaService = contaService;
    }

    public Movimentacao criarMovimentacao(Long contaId ,Movimentacao movimentacao){

        Optional<Conta> conta = contaService.buscarPorId(contaId);

        if(conta.isPresent()){

            Conta contaEncontrada =  conta.get();

            movimentacao.setConta(contaEncontrada);

            if(movimentacao.getTipo() == TipoMovimentacao.RECEITA){

                contaEncontrada.setSaldo(contaEncontrada.getSaldo().add(movimentacao.getValor()));

                } else if (movimentacao.getTipo() == TipoMovimentacao.DESPESA && contaEncontrada.getSaldo().compareTo(movimentacao.getValor()) >= 0){

                contaEncontrada.setSaldo(contaEncontrada.getSaldo().subtract(movimentacao.getValor()));

            } else {
                throw new IllegalArgumentException("Saldo insuficiente.");
            }

            movimentacao.setData(LocalDateTime.now());

            contaService.save(contaEncontrada);

            return movimentacaoRepository.save(movimentacao);
        }

        throw new IllegalArgumentException("Conta inexistente.");
    }

    public List<Movimentacao> listar(){
        return movimentacaoRepository.findAll();
    }

    public Optional<Movimentacao> buscarPorId(Long id){
        return movimentacaoRepository.findById(id);
    }

    public List<Movimentacao> listarPorConta(Long contaId){
        return movimentacaoRepository.listarPorConta(contaId);
    }
}
