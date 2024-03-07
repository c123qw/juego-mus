package mus.view;

import mus.view.Messages;

public class Messages {
	
	public static final String PROMPT = "Command > ";
	
	public static final String UNKNOWN_COMMAND = "Unknown command";

	public static final String DEBUG = "%n[DEBUG] Executing: %s%n";
	
	public static final String debug(String message) {
		return Messages.DEBUG.formatted(message);
	}
}
