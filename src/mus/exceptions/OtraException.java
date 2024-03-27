package mus.exceptions;

public class OtraException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public OtraException() {
		super(); 
	}
    public OtraException(String message) {
        super(message);
    }
    public OtraException(String message, Throwable cause){
    super(message, cause);
    }
    public OtraException(Throwable cause){ 
    	super(cause); 
    }
    OtraException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
