package com.wipro.chs.util;

public class SchedulingConflictException extends Exception {
	@Override
    public String toString() {
        return "Error: Scheduling conflict detected — Time slot overlaps with an existing hearing.";
    }
}
