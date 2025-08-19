package com.example.saep.Model.Tarefa;

public enum Status {
    A_FAZER ("A fazer"),
    FAZENDO ("Fazendo"),
    PRONTO ("Pronto");

    private final String status;

    Status (String status){
        this.status = status;
    }

}
