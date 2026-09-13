package dev.fadinha.livros.service;

import dev.fadinha.livros.entity.Livro;
import dev.fadinha.livros.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public List<Livro> buscarTodos(){
        List<Livro> lista = repository.findAll();
        return lista;
    }

    public Livro salvar(Livro livro){
        Livro salvo = repository.save(livro);
        return salvo;
    }

    public Livro buscar(Long id){
        Optional<Livro> opt = repository.findById(id);
        //Veio livro dentro do Optional? Retorna ele
        //Não veio, retorna null (eu que escolhi retornar o null)
        return opt.orElse(null);
    }

    public boolean deletar(Long id){
        Livro livro = buscar(id);
        if(livro == null){
            return false;
        }
        repository.delete(livro);
        return true;
    }

    public boolean alterar(Livro livro){
        if(buscar(livro.getId()) == null){
            return false;
        }
        repository.save(livro);
        return true;
    }

}
