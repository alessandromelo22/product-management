package com.alessandromelo.exception.sale;


public class StartDateInvalidException extends RuntimeException {
    public StartDateInvalidException() {
        super("The 'startDate' cannot be later than 'endDate'!");
    }
}
