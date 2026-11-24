package es.uclm.esi.iso2.parking.domain;

import java.time.LocalDateTime;

public class FechaHora {

    private LocalDateTime fecha;

    public FechaHora(LocalDateTime fecha) {
        this.fecha = fecha;
    }


    public LocalDateTime getFecha() {
        return fecha;
    }

    //Obtenemos el tiempo en minutos
    public int getTime() {
        return fecha.getHour() * 60 + fecha.getMinute();
    }
}
