package com.api.ferreteria.service;

import com.api.ferreteria.model.Huesped;
import com.api.ferreteria.repository.HuespedRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HuespedService {
    @Autowired
    private HuespedRepository huespedRepository;

    //Mostrar huesped
    public List<Huesped> getAllHuespedes(){
        return huespedRepository.findAll();
    }

    //Crear huesped
    public Huesped createHuesped(Huesped huesped){
        return huespedRepository.save(huesped);
    }

    //Editar Huesped
    public Huesped updateHuesped(Huesped huesped){
        return huespedRepository.save(huesped);
    }

    //Eliminar huesped
    public void deleteHuespedById(Long id){
        huespedRepository.deleteById(id);
    }

}
