package es.uclm.esi.iso2.parking.domain;

import es.uclm.esi.iso2.parking.exceptions.InvalidStayPeriodException;
import es.uclm.esi.iso2.parking.exceptions.InvalidTicketException;

import java.time.Duration;

public class Estancia {
    private FechaHora entrada;
    private FechaHora salida;

    public Estancia(FechaHora entrada, FechaHora salida) throws InvalidTicketException, InvalidStayPeriodException {
        if(entrada == null || salida == null) {
            throw new InvalidTicketException("La entrada y la salida no pueden ser nulas");
        }

        if(entrada.getFecha().isAfter(salida.getFecha())) {
            throw new InvalidStayPeriodException("La fecha/hora de salida debe ser posterior a la de entrada");
        }

        this.entrada = entrada;
        this.salida = salida;
    }

    //Metodo para calcular el coste total de la estancia aplicando la política de tarificación
    public double calcularCosteTotal(FechaHora entrada, FechaHora salida) {
        double coste = 0;
        long minutos = Duration.between(entrada.getFecha(), salida.getFecha()).toMinutes();

        if(minutos <= 30) {
            coste = 0;
        } else {
            long minutosFacturables = minutos - 30;
            coste = minutosFacturables * 0.05;
            double dias = Math.ceil((double) minutos / (24 * 60));
            double costeMaximo = dias * 20;

            if(coste > costeMaximo) {
                coste = costeMaximo;
            }
        }

        return coste;
    }

    public FechaHora getEntrada() {
        return entrada;
    }

    public FechaHora getSalida() {
        return salida;
    }
}
