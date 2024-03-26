package mus.exceptions;

public class OrdagoException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public OrdagoException() {
		super(); 
	}
	public OrdagoException(String message) {
        super(message);
    }
    public OrdagoException(String message, Throwable cause){
    super(message, cause);
    }
    public OrdagoException(Throwable cause){ 
    	super(cause); 
    }
    OrdagoException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
