package com.demo.app.utils;

public class WeekDay {
    private WeekDay(){}
    public static final int MONDAY = 1;
    public static final int TUESDAY = 2;
    public static final int WEDNESDAY = 3;
    public static final int THURSDAY = 4;
    public static final int FRIDAY = 5;
    public static final int SATURDAY = 6;
    public static final int SUNDAY = 7;

    public static String getDayName(int day) {
        switch (day) {
            case MONDAY: return "Thứ 2";
            case TUESDAY: return "Thứ 3";
            case WEDNESDAY: return "Thứ 4";
            case THURSDAY: return "Thứ 5";
            case FRIDAY: return "Thứ 6";
            case SATURDAY: return "Thứ 7";
            case SUNDAY: return "Chủ Nhật";
            default: return "N/A";
        }
    }
    public static String[] getAllDayNames() {
        return new String[]{
                getDayName(MONDAY),
                getDayName(TUESDAY),
                getDayName(WEDNESDAY),
                getDayName(THURSDAY),
                getDayName(FRIDAY),
                getDayName(SATURDAY),
                getDayName(SUNDAY)
        };
    }
}
