package com.tiagofran.financialcontrolapi.repository;

import com.tiagofran.financialcontrolapi.entity.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> listarPorConta(Long contaId);
}
