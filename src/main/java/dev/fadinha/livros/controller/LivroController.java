package dev.fadinha.livros.controller;

import dev.fadinha.livros.entity.Livro;
import dev.fadinha.livros.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*")
public class LivroController {

    @Autowired
    private LivroService service;

    @GetMapping("/teste")
    public ResponseEntity<String> teste(){

        return ResponseEntity.ok("Respondendo aqui");
    }

    @GetMapping("/buscar-todos")
    public ResponseEntity buscarTodos(){
        List<Livro> lista = service.buscarTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/buscar")
    public ResponseEntity buscarPorId(@RequestParam("id") Long id){
        Livro livro = service.buscar(id);
        if(livro == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(livro);
    }

    @DeleteMapping("/deletar")
    public ResponseEntity deletarPorId(@RequestParam("id") Long id){
        boolean livroEncontrado = service.deletar(id);
        if(livroEncontrado){
            return ResponseEntity.ok("Livro deletado com sucesso!");

        }
        return ResponseEntity.notFound().build();

    }

    @PostMapping("/salvar")
    public ResponseEntity salvar(@RequestBody Livro livro){
        if(livro.getId() != null){
            return ResponseEntity.badRequest().build();
        }
        service.salvar(livro);
        return ResponseEntity.ok("Dados salvos com sucesso!");
    }

    @PutMapping("/alterar")
    public ResponseEntity alterar(@RequestParam("id") Long id, @RequestBody Livro livro){
        livro.setId(id);
        if(service.alterar(livro)){
            return ResponseEntity.ok("Livro alterado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }

}
