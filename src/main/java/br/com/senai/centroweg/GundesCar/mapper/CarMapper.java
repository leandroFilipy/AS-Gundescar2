package br.com.senai.centroweg.GundesCar.mapper;

import br.com.senai.centroweg.GundesCar.dto.CarRequestDTO;
import br.com.senai.centroweg.GundesCar.dto.CarResponseDTO;
import br.com.senai.centroweg.GundesCar.model.Carro;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public Carro paraEntidade(CarRequestDTO carRequestDTO){

        return new Carro(
                carRequestDTO.modelo(),
                carRequestDTO.ano(),
                carRequestDTO.marca(),
                carRequestDTO.cor(),
                carRequestDTO.preco(),
                carRequestDTO.peso()
        );
    }
    public CarResponseDTO paraResposta (Carro carro){
        return new CarResponseDTO(
                carro.getId(),
                carro.getModelo(),
                carro.getAno(),
                carro.getMarca(),
                carro.getCor(),
                carro.getPreco(),
                carro.getPeso()
        );
    }
}
