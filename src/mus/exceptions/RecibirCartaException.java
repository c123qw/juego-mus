package mus.exceptions;

public class RecibirCartaException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public RecibirCartaException() {
		super(); 
	}
    public RecibirCartaException(String message) {
        super(message);
    }
    public RecibirCartaException(String message, Throwable cause){
    super(message, cause);
    }
    public RecibirCartaException(Throwable cause){ 
    	super(cause); 
    }
    RecibirCartaException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}