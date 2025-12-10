package com.wipro.chs.util;

public class InvalidCaseException extends Exception {
	@Override
    public String toString() {
        return "Error: The given case ID does not exist in the system.";
    }

}
