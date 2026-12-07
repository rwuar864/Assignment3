package mru.tsc.exceptions;

/**
 * Represents an exception thrown when a toy is assigned a negative price.
 */
public class NegativePriceException extends Exception{
    public NegativePriceException(String message){
        super(message);

    }
}