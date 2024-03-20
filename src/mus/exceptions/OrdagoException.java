package mus.exceptions;

public class OrdagoException extends Exception {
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
