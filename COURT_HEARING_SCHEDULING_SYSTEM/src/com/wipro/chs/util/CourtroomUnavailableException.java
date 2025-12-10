package com.wipro.chs.util;

public class CourtroomUnavailableException extends Exception{

	 @Override
	    public String toString() {
	        return "Error: Courtroom is already booked for the selected date and time slot.";
	    }
}
