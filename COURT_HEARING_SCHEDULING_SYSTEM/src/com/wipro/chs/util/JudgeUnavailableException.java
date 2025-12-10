package com.wipro.chs.util;

public class JudgeUnavailableException extends Exception {

	@Override
    public String toString() {
        return "Error: Judge is not available for the selected date and time slot.";
    }
}
