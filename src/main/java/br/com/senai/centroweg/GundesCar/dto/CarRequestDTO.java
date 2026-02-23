package br.com.senai.centroweg.GundesCar.dto;

public record CarRequestDTO(
                            String modelo,
                            int ano,
                            String marca,
                            String cor,
                            double preco,
                            double peso) {
}
