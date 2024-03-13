package mus.command;

import mus.logic.Game;

public abstract class Command {
	  protected abstract String getName();
	  protected abstract String getShortcut();

	  
	  /**
		 * Execute the command.
		 * 
		 * @param game Where to execute the command.
		 * 
		 * @return {@code ExecutionResult} representing if command was successful and if board must be printed
		 */
	  
	  public abstract Command parse(String[] commandWords);
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
	  
	  public abstract boolean execute(Game game);
	  
}
