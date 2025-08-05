package com.api.ferreteria.service;

import com.api.ferreteria.model.Huesped;
import com.api.ferreteria.model.Reserva;
import com.api.ferreteria.repository.HuespedRepository;
import com.api.ferreteria.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    //Mostrar huesped
    public List<Reserva> getAllReservas(){
        return reservaRepository.findAll();
    }

    //Crear huesped
    public Reserva createReserva(Reserva reserva){
        return reservaRepository.save(reserva);
    }

    //Editar Huesped
    public Reserva updateReserva(Reserva reserva){
        return reservaRepository.save(reserva);
    }

    //Eliminar huesped
    public void deleteReservaById(Long id){
        reservaRepository.deleteById(id);
    }
}
