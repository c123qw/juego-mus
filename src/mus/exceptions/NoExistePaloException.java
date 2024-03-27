package mus.exceptions;

public class NoExistePaloException extends CreacionCartaException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public NoExistePaloException() {
		super(); 
	}
    public NoExistePaloException(String message) {
        super(message);
    }
    public NoExistePaloException(String message, Throwable cause){
    super(message, cause);
    }
    public NoExistePaloException(Throwable cause){ 
    	super(cause); 
    }
    NoExistePaloException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}
