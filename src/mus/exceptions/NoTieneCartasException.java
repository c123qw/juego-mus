package mus.exceptions;

public class NoTieneCartasException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public NoTieneCartasException() {
		super(); 
	}
    public NoTieneCartasException(String message) {
        super(message);
    }
    public NoTieneCartasException(String message, Throwable cause){
    super(message, cause);
    }
    public NoTieneCartasException(Throwable cause){ 
    	super(cause); 
    }
    NoTieneCartasException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
