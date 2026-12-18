package cl.dsy1102.sportbook.dao;

import cl.dsy1102.sportbook.model.Reserva;
import java.util.List;

public interface ReservaDAO {
    boolean crear(Reserva reserva);
    List<Reserva> listarTodas();
    boolean actualizarEstado(int idReserva, String nuevoEstado);
    boolean eliminar(int idReserva);
}