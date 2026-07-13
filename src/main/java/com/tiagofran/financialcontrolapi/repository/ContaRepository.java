package com.tiagofran.financialcontrolapi.repository;

import com.tiagofran.financialcontrolapi.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta,Long> {
}
