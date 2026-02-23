package br.com.senai.centroweg.GundesCar.service;

import br.com.senai.centroweg.GundesCar.dto.CarRequestDTO;
import br.com.senai.centroweg.GundesCar.dto.CarResponseDTO;
import br.com.senai.centroweg.GundesCar.mapper.CarMapper;
import br.com.senai.centroweg.GundesCar.model.Carro;
import br.com.senai.centroweg.GundesCar.repository.CarroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarroService {

    private final CarroRepository carroRepository;
    private final CalculadoraDeDesconto calculadoraDeDesconto;
    private final CarMapper carMapper;

    public CarroService (CarroRepository carroRepository, CalculadoraDeDesconto calculadoraDeDesconto, CarMapper carMapper, CarMapper carMapper1){
        this.carroRepository=carroRepository;

        this.calculadoraDeDesconto = calculadoraDeDesconto;
        this.carMapper = carMapper;
    }

    public CarResponseDTO cadastrarCarro (CarRequestDTO carRequestDTO) throws SQLException, SQLException {
        Carro carro1 = carMapper.paraEntidade(carRequestDTO);
        Carro carro2 = carroRepository.cadastrarCarro(carro1);
        CarResponseDTO carResponseDTO = carMapper.paraResposta(carro2);
        return carResponseDTO;
    }

    public List<CarResponseDTO> verCarros() throws SQLException{
        List<Carro> carros = carroRepository.verCarros();
        List<CarResponseDTO> dtos = new ArrayList<>();

        for(Carro carro : carros){
            dtos.add(carMapper.paraResposta(carro));
        }
        return dtos;
    }

    public List<CarResponseDTO> verCarrosFiltrados (String marca) throws SQLException {
        List<Carro> carros = carroRepository.verCarrosFiltrados(marca);
        List<CarResponseDTO> dtos = new ArrayList<>();

        for (Carro carro : carros) {
            double precoComDesconto = calculadoraDeDesconto.calcularPrecoFinal(carro.getAno(), carro.getPreco());
            carro.setPreco(precoComDesconto);

            dtos.add(carMapper.paraResposta(carro));
        }
        return dtos;
    }


    public CarResponseDTO escolherCarro(int id) throws SQLException{
        Carro carro = carroRepository.escolherCarro(id);
        if(carro == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Carro não existe");
        }
        double precoComDesconto = calculadoraDeDesconto.calcularPrecoFinal(carro.getAno(), carro.getPreco());
        carro.setPreco(precoComDesconto);

        CarResponseDTO carResponseDTO = carMapper.paraResposta(carro);
        return carResponseDTO;
    }

    public CarResponseDTO comprarCarro(int id) throws SQLException{
        CarResponseDTO carResponseDTO = escolherCarro(id);
        carroRepository.comprarCarro(id);

        return carResponseDTO;
    }
}
