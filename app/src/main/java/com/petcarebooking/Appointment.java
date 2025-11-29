package com.petcarebooking;

public class Appointment {
    private String service;
    private String day;
    private String time;
    private String stu;
    private String uid;
    private String BookedTo;
    private String id;


    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStu() {
        return stu;
    }

    public void setStu(String stu) {
        this.stu = stu;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getBookedTo() {
        return BookedTo;
    }

    public void setBookedTo(String bookedTo) {
        BookedTo = bookedTo;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
