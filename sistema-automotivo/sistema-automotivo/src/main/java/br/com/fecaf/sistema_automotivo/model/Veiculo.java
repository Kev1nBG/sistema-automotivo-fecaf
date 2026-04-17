package br.com.fecaf.sistema_automotivo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tb_veiculos")
@Data // Isso gera Getters, Setters e o encapsulamento automaticamente
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos baseados nos requisitos do trabalho
    private String marca;          // [cite: 39, 80]
    private String modelo;         // [cite: 39, 80]
    private Integer ano;           // [cite: 39, 80]
    private String cor;            // [cite: 39, 80]
    private Double preco;          // [cite: 39, 80]
    private Long quilometragem;    // [cite: 39, 80]
    private String status;         // Ex: Disponível, Vendido [cite: 39, 80]

}

