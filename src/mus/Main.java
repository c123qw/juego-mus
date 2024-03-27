package mus;

import mus.control.Controller;
import mus.exceptions.OtraException;

public class Main {
	public static void main(String[] args) {
		try {
	        Controller controller = new Controller();
	        controller.run();
		}catch(OtraException e) {
			System.out.println(e.getMessage());
		}
    }
}