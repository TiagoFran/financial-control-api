package com.tiagofran.financialcontrolapi.controller;

import com.tiagofran.financialcontrolapi.dto.ContaRequestDTO;
import com.tiagofran.financialcontrolapi.dto.ContaResponseDTO;
import com.tiagofran.financialcontrolapi.entity.Conta;
import com.tiagofran.financialcontrolapi.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    private ContaResponseDTO converterParaDTO(Conta conta) {
         return new ContaResponseDTO(conta.getId(),conta.getNome(),conta.getSaldo(),conta.getLimite());
    }

    @PostMapping
    public ResponseEntity<ContaResponseDTO> criar(@Valid @RequestBody ContaRequestDTO dto) {

        Conta conta = new  Conta();

        conta.setNome(dto.nome());
        conta.setLimite(dto.limite());

        Conta contaSalva = contaService.criarConta(conta);

        return ResponseEntity.status(HttpStatus.CREATED).body(converterParaDTO(contaSalva));
    }

    @GetMapping
    public List<ContaResponseDTO> listar() {

        List<Conta> contas = contaService.listarContas();
        List<ContaResponseDTO> contasDTO = new ArrayList<>();

        for (Conta conta : contas) {
            contasDTO.add(converterParaDTO(conta));
        }

        return contasDTO;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaResponseDTO> buscarPorId(@PathVariable Long id) {

        Optional<Conta> encontrado = contaService.buscarPorId(id);

        if (encontrado.isPresent()) {
            return ResponseEntity.ok(converterParaDTO(encontrado.get()));
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ContaRequestDTO dto) {

        Conta contaAtualizada = new  Conta();

        contaAtualizada.setNome(dto.nome());
        contaAtualizada.setLimite(dto.limite());

        Optional<Conta> conta = contaService.atualizarConta(id ,contaAtualizada);

        if (conta.isPresent()) {
            return ResponseEntity.ok(converterParaDTO(conta.get()));
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        boolean encontrado = contaService.removerConta(id);

        if (encontrado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
