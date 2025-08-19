package com.example.saep.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.saep.Model.Tarefa.TarefaModel;
import com.example.saep.Service.TarefasService;

@RestController
@CrossOrigin(origins =  "*")
@RequestMapping ("empresa/tarefas")
public class TarefaController {

    @Autowired 
    private TarefasService service;

    @GetMapping 
    public List <TarefaModel> buscarTarefa (){
        return service.buscar();
    }

    @GetMapping ("/{id}")
    public ResponseEntity <TarefaModel> buscarTarefaID(@PathVariable Long id){
        return service.buscarId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TarefaModel adicionar (@RequestBody TarefaModel tarefa){
        return service.adicionar(tarefa);
    }

    @PutMapping ("/{id}")
    public ResponseEntity <TarefaModel> editar(@RequestBody TarefaModel tarefa, @PathVariable Long id){
        if (!service.buscarId(id).isPresent()){
            return ResponseEntity.notFound().build();
        }
        tarefa.setId(id);
        return ResponseEntity.ok(service.adicionar(tarefa));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity <Void> deletar(@PathVariable Long id){
        if (!service.buscarId(id).isPresent()){
            return ResponseEntity.notFound().build();
        }
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
