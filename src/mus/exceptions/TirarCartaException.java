package mus.exceptions;

public class TirarCartaException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public TirarCartaException() {
		super(); 
	}
    public TirarCartaException(String message) {
        super(message);
    }
    public TirarCartaException(String message, Throwable cause){
    super(message, cause);
    }
    public TirarCartaException(Throwable cause){ 
    	super(cause); 
    }
    TirarCartaException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
