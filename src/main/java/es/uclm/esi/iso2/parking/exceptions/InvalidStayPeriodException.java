package es.uclm.esi.iso2.parking.exceptions;

// Excepción que se lanza cuando la hora de salida no es posterior a la hora de entrada.

public class InvalidStayPeriodException extends Exception {

    public InvalidStayPeriodException(String message) {
        super(message);
    }
}
