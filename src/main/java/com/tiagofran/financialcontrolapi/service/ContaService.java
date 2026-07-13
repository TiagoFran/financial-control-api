package com.tiagofran.financialcontrolapi.service;

import com.tiagofran.financialcontrolapi.entity.Conta;
import com.tiagofran.financialcontrolapi.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ContaService {

    private final ContaRepository contaRepository;
    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public Conta save(Conta conta){
        return contaRepository.save(conta);
    }

    public Conta criarConta(Conta conta){
        conta.setSaldo(BigDecimal.ZERO);
        return contaRepository.save(conta);
    }

    public List<Conta> listarContas(){
        return contaRepository.findAll();
    }

    public Optional<Conta> buscarPorId(Long id){
        return contaRepository.findById(id);
    }

    public Optional<Conta> atualizarConta(Long id, Conta contaAtualizada){

        Optional<Conta> existente = buscarPorId(id);

        if(existente.isPresent()){

            Conta conta = existente.get();

            conta.setNome(contaAtualizada.getNome());
            conta.setLimite(contaAtualizada.getLimite());

            return Optional.of(contaRepository.save(conta));
        }

        return Optional.empty();
    }

    public boolean removerConta(Long id){

        Optional<Conta> existente = buscarPorId(id);

        if(existente.isPresent()){
            contaRepository.delete(existente.get());
            return true;
        }

        return false;
    }
}
