package es.uclm.esi.iso2.parking.exceptions;

// Excepción que se lanza cuando el ticket es nulo

public class InvalidTicketException extends Exception {
    public InvalidTicketException(String message) {
        super(message);
    }
}
