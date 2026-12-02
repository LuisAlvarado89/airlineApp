package org.airline.dao;

import org.airline.model.Passenger;
import java.util.List;

public interface PassengerDao {
    Passenger buscarPorId(String nif);
    List<Passenger> buscarTodos();
    void guardar(Passenger passenger);
    void actualizar(Passenger passenger);
    void eliminarPorId(String nif);
}