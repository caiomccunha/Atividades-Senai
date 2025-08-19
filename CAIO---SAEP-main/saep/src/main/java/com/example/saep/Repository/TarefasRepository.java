package com.example.saep.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.saep.Model.Tarefa.TarefaModel;

@Repository
public interface TarefasRepository extends JpaRepository <TarefaModel, Long> {
}
