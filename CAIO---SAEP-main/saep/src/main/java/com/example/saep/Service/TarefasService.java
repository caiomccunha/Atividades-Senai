package com.example.saep.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.saep.Model.Tarefa.TarefaModel;
import com.example.saep.Repository.TarefasRepository;

@Service
public class TarefasService {
    @Autowired
    private TarefasRepository repository;

    public List <TarefaModel> buscar(){
        return repository.findAll();
    }

    public Optional <TarefaModel> buscarId(Long id){
        return repository.findById(id);
    }

    public TarefaModel adicionar (TarefaModel tarefa){
        return repository.save(tarefa);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
