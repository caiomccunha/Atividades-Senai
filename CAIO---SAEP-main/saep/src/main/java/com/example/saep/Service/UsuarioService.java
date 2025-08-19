package com.example.saep.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.saep.Model.UsuarioModel;
import com.example.saep.Repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository repository;

    public List <UsuarioModel> buscarUsuario (){
        return repository.findAll();
    }

    public Optional <UsuarioModel> buscarUsuarioPorID(Long id){
        return repository.findById(id);
    }

    public UsuarioModel adicionarUsuario (UsuarioModel usuario){
        return repository.save(usuario);
    }

    public void removerUsuario (Long id){
        repository.deleteById(id);
    }

}
