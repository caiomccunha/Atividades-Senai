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

import com.example.saep.Model.UsuarioModel;
import com.example.saep.Service.UsuarioService;

@RestController
@CrossOrigin (origins = "*")
@RequestMapping ("empresa/usuario")

public class UsuarioController {
    @Autowired 
    private UsuarioService service;

    @GetMapping 
    public List <UsuarioModel> buscar (){
        return service.buscarUsuario();
    }

    @GetMapping ("/{id}")
    public ResponseEntity <UsuarioModel> buscarPorID(@PathVariable Long id){
        return service.buscarUsuarioPorID(id).map(ResponseEntity :: ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public UsuarioModel adicionar (@RequestBody UsuarioModel usuario){
        return service.adicionarUsuario(usuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity <UsuarioModel> editarUsuario (@PathVariable Long id, @RequestBody UsuarioModel usuario){
        if (!service.buscarUsuarioPorID(id).isPresent()){
            return ResponseEntity.notFound().build();
        }
        usuario.setId(id);
        return ResponseEntity.ok(service.adicionarUsuario(usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deletar(@PathVariable Long id){
        if (!service.buscarUsuarioPorID(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        service.removerUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
