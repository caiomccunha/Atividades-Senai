package PROVA.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "livros")
@Getter
@Setter
@NoArgsConstructor
public class livrosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String titulo;

    @Column (nullable = false, length = 255)
    private String autor;

    @Column (nullable = false, length = 80)
    private String genero;

    @Column (nullable = false)
    private String status;

    @Column (nullable = false)
    private LocalDate dataCadastro;

    @ManyToOne 
    @JoinColumn (name = "bibliotecario_id")
    private bibliotecarioModel bibliotecario;

    
}   
