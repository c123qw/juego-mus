package mus.exceptions;

public class CreacionCartaException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public CreacionCartaException() {
		super(); 
	}
    public CreacionCartaException(String message) {
        super(message);
    }
    public CreacionCartaException(String message, Throwable cause){
    super(message, cause);
    }
    public CreacionCartaException(Throwable cause){ 
    	super(cause); 
    }
    CreacionCartaException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
