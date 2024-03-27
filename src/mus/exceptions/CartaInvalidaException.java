package mus.exceptions;

public class CartaInvalidaException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public CartaInvalidaException() {
		super(); 
	}
    public CartaInvalidaException(String message) {
        super(message);
    }
    public CartaInvalidaException(String message, Throwable cause){
    super(message, cause);
    }
    public CartaInvalidaException(Throwable cause){ 
    	super(cause); 
    }
    CartaInvalidaException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
