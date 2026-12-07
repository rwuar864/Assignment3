package mru.tsc.exceptions;

/**
 * Represents an exception thrown when the minimum number of players
 * for a board game is greater than the maximum number of players.
 */
public class MinPlayersGreaterThanMaxException extends Exception{
    public MinPlayersGreaterThanMaxException(String message){
        super(message);
    }
}