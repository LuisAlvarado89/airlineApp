package org.airline.dao;

import org.airline.model.Airline;
import java.util.List;

public interface AirlineDao {
    Airline buscarPorId(int id);
    List<Airline> buscarTodos();
    int guardar(Airline airline);
    void actualizar(Airline airline);
    void eliminarPorId(int id);
}