package br.com.senai.centroweg.GundesCar.dto;

public record CarResponseDTO(
        int id,
        String modelo,
        int ano,
        String marca,
        String cor,
        double preco,
        double peso
) {
}
