package br.com.lucas.learn.api.controller;

import br.com.lucas.learn.api.model.Pessoa;
import br.com.lucas.learn.api.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @GetMapping
    public List<Pessoa> listar(){
        return pessoaRepository.findAll();
    }

    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa){
        return pessoaRepository.save(pessoa);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscarPorId(@PathVariable Long id){
        return pessoaRepository.findById(id)
                .map(pessoa -> ResponseEntity.ok().body(pessoa))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizar(@PathVariable Long id, @RequestBody Pessoa novaPessoa){
        return pessoaRepository.findById(id)
                .map(pessoaExistente -> {
                    pessoaExistente.setNome(novaPessoa.getNome());
                    pessoaExistente.setEndereco(novaPessoa.getEndereco());
                    pessoaExistente.setTelefone(novaPessoa.getTelefone());
                    pessoaExistente.setAtivo(novaPessoa.isAtivo());
                    Pessoa pessoaAtualizada = pessoaRepository.save(pessoaExistente);
                    return ResponseEntity.ok().body(pessoaAtualizada);
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        return pessoaRepository.findById(id)
                .map(pessoa -> {
                    pessoaRepository.delete(pessoa);
                    return ResponseEntity.ok().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
