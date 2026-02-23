package br.com.senai.centroweg.GundesCar.controller;

import br.com.senai.centroweg.GundesCar.dto.CarRequestDTO;
import br.com.senai.centroweg.GundesCar.dto.CarResponseDTO;
import br.com.senai.centroweg.GundesCar.model.Carro;
import br.com.senai.centroweg.GundesCar.service.CarroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/carros")
@CrossOrigin(origins = "http://localhost:3000") // URL aqui fagundes
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service){
        this.service=service;
    }

    @PostMapping("/add")
    public CarResponseDTO addCarro(@RequestBody CarRequestDTO carRequestDTO){

       try{
           return service.cadastrarCarro(carRequestDTO);
       }catch (SQLException e){
           throw new RuntimeException(e.getMessage());
       }
    }

    @GetMapping("/list")
    public List<CarResponseDTO> getCarros(){
        try {
            return service.verCarros();

        }catch(SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/list/{marca}")
    public List<CarResponseDTO> getCarrosFiltrados(@PathVariable String marca){
        try {
            return service.verCarrosFiltrados(marca);

        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/comprar/{id}")
    public ResponseEntity<String> comprarCarro(@PathVariable int id){
        try{
            service.escolherCarro(id);
            CarResponseDTO carro = service.comprarCarro(id);
            return ResponseEntity.status(201).body("Carro comprado com sucesso!\n" + "\n \nO carro comprado foi: \n"
                    + "\nid do Carro: " + carro.id()
                    + "\nmodelo do Carro: " + carro.modelo()
                    + "\nano do carro: " + carro.ano()
                    + "\ncor do Carro: " + carro.cor()
                    + "\npreço do Carro: " + carro.preco()
                    + "\npeso do Carro: " + carro.peso());

        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

}
