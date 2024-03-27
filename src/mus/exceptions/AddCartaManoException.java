package mus.exceptions;

public class AddCartaManoException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public AddCartaManoException() {
		super(); 
	}
    public AddCartaManoException(String message) {
        super(message);
    }
    public AddCartaManoException(String message, Throwable cause){
    super(message, cause);
    }
    public AddCartaManoException(Throwable cause){ 
    	super(cause); 
    }
    AddCartaManoException(String message, Throwable cause,
    boolean enableSuppression, boolean writableStackTrace){
    super(message, cause, enableSuppression, writableStackTrace);
    }
}