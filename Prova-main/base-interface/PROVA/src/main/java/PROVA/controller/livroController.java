package PROVA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import PROVA.model.livrosModel;
import PROVA.service.livrosService;

@RestController
@CrossOrigin (origins = "*")
@RequestMapping ("api/livros")
public class livroController {
    @Autowired
    private livrosService service;

    @GetMapping
    public List<livrosModel> listarLivros(){
        return service.listarLivros();
    }

    @GetMapping ("/{id}")
    public ResponseEntity <livrosModel> buscarPorId(@PathVariable Long id){
        return service.buscarPorID(id).map(ResponseEntity :: ok).orElse(ResponseEntity.notFound().build());
    }

      @GetMapping ("/filtrar/{bibliotecario_id}")
            public ResponseEntity <List <livrosModel>> filtrar(
             @PathVariable Long bibliotecario_id){
                 List <livrosModel> result;

            if(bibliotecario_id != null){
                result = service.listarPorBibliotecario(bibliotecario_id);
            }else {
                result = service.listarLivros();
            }

            return result.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(result);
        }

    @PostMapping 
    public livrosModel adicionarLivros(@RequestBody livrosModel livros){
        return service.adicionarLivro(livros);
    }

    @PutMapping("/{id}")
    public ResponseEntity <livrosModel> editarLivros(@RequestBody livrosModel livros, @PathVariable Long id){
        if(!service.buscarPorID(id).isPresent()){
            return ResponseEntity.notFound().build();
        }
        livros.setId(id);
        return ResponseEntity.ok(service.adicionarLivro(livros));
    }

}
