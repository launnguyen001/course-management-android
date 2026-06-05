package com.demo.app.models;

public class ScheduleListItem {
    private int id;
    private int courseId;
    private String courseCode;
    private String roomName;
    private int weekday;
    private int startMinute;
    private int endMinute;

    public ScheduleListItem() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public int getWeekday() { return weekday; }
    public void setWeekday(int weekday) { this.weekday = weekday; }

    public int getStartMinute() { return startMinute; }
    public void setStartMinute(int startMinute) { this.startMinute = startMinute; }

    public int getEndMinute() { return endMinute; }
    public void setEndMinute(int endMinute) { this.endMinute = endMinute; }

    public String getTimeString() {
        return String.format("%02d:%02d - %02d:%02d", 
            startMinute / 60, startMinute % 60, 
            endMinute / 60, endMinute % 60);
    }
}
