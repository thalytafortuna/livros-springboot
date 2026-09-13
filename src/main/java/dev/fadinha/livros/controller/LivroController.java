package dev.fadinha.livros.controller;

import dev.fadinha.livros.entity.Livro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @GetMapping("/teste")
    public ResponseEntity<String> teste(){

        return ResponseEntity.ok("Respondendo aqui");
    }

    @GetMapping("/buscar-todos")
    public ResponseEntity<List<Livro>> buscarTodos(){
        return ResponseEntity.ok(null);
    }

    @GetMapping("/buscar")
    public ResponseEntity<Livro> buscarPorId(@RequestParam("id") Long id){
        System.out.println(id);
        return ResponseEntity.ok(null);
    }

    @DeleteMapping("/deletar")
    public ResponseEntity<String> deletarPorId(@RequestParam("id") Long id){
        return ResponseEntity.ok("Deletado com sucesso!");
    }

    @PostMapping("/salvar")
    public ResponseEntity<String> salvar(@RequestBody Livro livro){
        return ResponseEntity.ok("Dados salvos com sucesso!");
    }

    @PutMapping("/alterar")
    public ResponseEntity<String> alterar(@RequestParam("id") Long id, @RequestBody Livro livro){
        return ResponseEntity.ok("Livro alterado com sucesso!");
    }

}
