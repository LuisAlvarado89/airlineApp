package org.airline.dao;

import org.airline.model.Flight;
import java.util.List;

public interface FlightDao {
    Flight buscarPorId(int flightNumber);
    List<Flight> buscarTodos();
    void guardar(Flight flight);
    void actualizar(Flight flight);
    void eliminarPorId(int flightNumber);
}