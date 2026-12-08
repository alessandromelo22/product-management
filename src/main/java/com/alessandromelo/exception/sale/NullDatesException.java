package com.alessandromelo.exception.sale;

public class NullDatesException extends RuntimeException {
    public NullDatesException() {
        super("The 'startDate' and 'endDate' cannot be null!");
    }
}
