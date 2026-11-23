package es.uclm.esi.iso2.parking.domain;

import es.uclm.esi.iso2.parking.exceptions.InvalidStayPeriodException;
import es.uclm.esi.iso2.parking.exceptions.InvalidTicketException;

public class Estancia {
    private FechaHora entrada;
    private FechaHora salida;
    private double costeTotal;

    public Estancia(FechaHora entrada, FechaHora salida) throws InvalidTicketException, InvalidStayPeriodException {
        if(entrada == null || salida == null) {
            throw new InvalidTicketException("La entrada y la salida no pueden ser nulas");
        }

        if(entrada.getFecha().isAfter(salida.getFecha())) {
            throw new InvalidStayPeriodException("La fecha/hora de salida debe ser posterior a la de entrada");
        }

        this.entrada = entrada;
        this.salida = salida;
        this.costeTotal = 0;
    }

    //Metodo para calcular el coste total de la estancia aplicando la política de tarificación
    public double calcularCosteTotal(FechaHora entrada, FechaHora salida) {
        double coste = 0;
        int minutos = salida.getTime() - entrada.getTime();

        if(minutos <= 30) {
            coste = 0;
        } else {
            int minutosFacrurables = minutos - 30;
            coste = minutosFacrurables * 0.05;
            int dias = (int) Math.ceil((double) minutos / (24 * 60));
            int costeMaximo = dias * 20;

            if(coste > costeMaximo) {
                coste = costeMaximo;
            }
        }

        return costeTotal;
    }

    public FechaHora getEntrada() {
        return entrada;
    }

    public FechaHora getSalida() {
        return salida;
    }

    public double getCosteTotal() {
        return costeTotal;
    }
}
