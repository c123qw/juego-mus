package mus.exceptions;

public class NoExisteNumeroException extends CreacionCartaException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public NoExisteNumeroException() {
		super(); 
	}
    public NoExisteNumeroException(String message) {
        super(message);
    }
    public NoExisteNumeroException(String message, Throwable cause){
    super(message, cause);
    }
    public NoExisteNumeroException(Throwable cause){ 
    	super(cause); 
    }
    NoExisteNumeroException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
