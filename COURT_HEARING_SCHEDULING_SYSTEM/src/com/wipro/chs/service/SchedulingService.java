package com.wipro.chs.service;

import java.util.ArrayList;
import java.util.UUID;

import com.wipro.chs.entity.Case;
import com.wipro.chs.entity.Judge;
import com.wipro.chs.entity.Courtroom;
import com.wipro.chs.entity.Hearing;

import com.wipro.chs.util.InvalidCaseException;
import com.wipro.chs.util.JudgeUnavailableException;
import com.wipro.chs.util.CourtroomUnavailableException;
import com.wipro.chs.util.HearingNotFoundException;
import com.wipro.chs.util.SchedulingConflictException;
public class SchedulingService {
    private ArrayList<Case> caseList;
    private ArrayList<Judge> judgeList;
    private ArrayList<Courtroom> roomList;
    private ArrayList<Hearing> hearingList;
    
    public SchedulingService(ArrayList<Case> cases,ArrayList<Judge> judges,ArrayList<Courtroom> rooms, ArrayList<Hearing> hearings) {
        this.caseList = cases;
        this.judgeList = judges;
        this.roomList = rooms;
        this.hearingList = hearings;
    }

    public boolean validateCase(String caseId) throws InvalidCaseException {
        for (Case c : caseList) {
            if (c.getCaseId().equals(caseId)) {
                return true;
            }
        }
        throw new InvalidCaseException();
    }
    
    public boolean checkJudgeAvailability(String judgeId, String date, String timeSlot)
            throws JudgeUnavailableException {

        for (Hearing h : hearingList) {
            if (h.getJudgeId().equals(judgeId) &&
                h.getDate().equals(date) &&
                h.getTimeSlot().equals(timeSlot)) {
                throw new JudgeUnavailableException();
            }
        }
        return true;
    }
    
    public boolean checkRoomAvailability(String roomId, String date, String timeSlot)
            throws CourtroomUnavailableException {

        for (Hearing h : hearingList) {
            if (h.getRoomId().equals(roomId) &&h.getDate().equals(date) &&h.getTimeSlot().equals(timeSlot)) {
                throw new CourtroomUnavailableException();
            }
        }
        return true;
    }
    public Hearing scheduleHearing(String caseId, String judgeId, String roomId,
                                   String date, String timeSlot) throws Exception {
        validateCase(caseId);
        checkJudgeAvailability(judgeId, date, timeSlot);
        checkRoomAvailability(roomId, date, timeSlot);
        checkSchedulingConflict(caseId, date, timeSlot);
        String hearingId = "H" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Hearing hearing = new Hearing(hearingId,caseId,judgeId,roomId,date,timeSlot);
        hearingList.add(hearing);
        return hearing;
    }
    public void cancelHearing(String hearingId) throws HearingNotFoundException {
        for (Hearing h : hearingList) {
            if (h.getHearingId().equals(hearingId)) {
                hearingList.remove(h);
                return;
            }
        }
        throw new HearingNotFoundException();
    }
    public boolean checkSchedulingConflict(String caseId, String date, String timeSlot)
            throws SchedulingConflictException {

        for (Hearing h : hearingList) {
            if (h.getCaseId().equals(caseId) &&
                h.getDate().equals(date) &&
                h.getTimeSlot().equals(timeSlot)) {

                throw new SchedulingConflictException();
            }
        }
        return true;
    }
    public void printCaseHearings(String caseId) {
        boolean found = false;

        for (Hearing h : hearingList) {
            if (h.getCaseId().equals(caseId)) {
                System.out.println(h);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No hearings found for Case ID: " + caseId);
        }
    }

    public void printDailySchedule(String date) {
        boolean found = false;

        for (Hearing h : hearingList) {
            if (h.getDate().equals(date)) {
                System.out.println(h);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No hearings scheduled for Date: " + date);
        }
    }
}
