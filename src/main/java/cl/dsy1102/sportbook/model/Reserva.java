package cl.dsy1102.sportbook.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private int idReserva;
    private String nombreCliente;
    private String rutCliente;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int horasDuracion;
    private int totalPagar;
    private String estado;
    private int idEspacio;

    public Reserva(int idReserva, String nombreCliente, String rutCliente, LocalDate fecha,
                   LocalTime horaInicio, int horasDuracion, int totalPagar, String estado, int idEspacio) {
        this.idReserva = idReserva;
        this.nombreCliente = nombreCliente;
        this.rutCliente = rutCliente;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horasDuracion = horasDuracion;
        this.totalPagar = totalPagar;
        this.estado = estado;
        this.idEspacio = idEspacio;
    }

    public Reserva(String nombreCliente, String rutCliente, LocalDate fecha,
                   LocalTime horaInicio, int horasDuracion, int totalPagar, String estado, int idEspacio) {
        this(0, nombreCliente, rutCliente, fecha, horaInicio, horasDuracion, totalPagar, estado, idEspacio);
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getHorasDuracion() {
        return horasDuracion;
    }

    public void setHorasDuracion(int horasDuracion) {
        this.horasDuracion = horasDuracion;
    }

    public int getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(int totalPagar) {
        this.totalPagar = totalPagar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdEspacio() {
        return idEspacio;
    }

    public void setIdEspacio(int idEspacio) {
        this.idEspacio = idEspacio;
    }
}