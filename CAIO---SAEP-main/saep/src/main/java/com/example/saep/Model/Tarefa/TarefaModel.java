package com.example.saep.Model.Tarefa;

import java.time.LocalDate;

import com.example.saep.Model.UsuarioModel;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tarefas")
@Getter
@Setter
@NoArgsConstructor

public class TarefaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    private String setor;

    @Column (nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    private Prioridades prioridade;

    @Column(nullable = false)
    private LocalDate cadastro;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "usuario" , nullable =  false)
    private UsuarioModel usuario;
}
