package com.wipro.chs.util;

public class HearingNotFoundException extends Exception {
    
    public HearingNotFoundException() {
        super("Error: Hearing record not found. Unable to cancel or modify.");
    }

    @Override
    public String toString() {
        return "Error: Hearing record not found. Unable to cancel or modify.";
    }
}
