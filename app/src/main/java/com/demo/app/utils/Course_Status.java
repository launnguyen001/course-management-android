package com.demo.app.utils;

public class Course_Status {
    private Course_Status(){

    }
    public static final String DRAFT = "DRAFT";
    public static final String SCHEDULED = "SCHEDULED";
    public static final String OPEN = "OPEN";
    public static final String ONGOING = "ONGOING";
    public static final String CANCELLED ="CANCELLED";
    public static final String CLOSED = "CLOSED";

    public static String getStatusName(String status) {

        switch (status) {
            case DRAFT:
                return "Bản nháp";

            case SCHEDULED:
                return "Đã xếp lịch";

            case OPEN:
                return "Đang mở";

            case ONGOING:
                return "Đang học";

            case CANCELLED:
                return "Đã hủy";

            case CLOSED:
                return "Đã kết thúc";

            default:
                return status;
        }
    }

    public static String[] getAllStatus() {
        return new String[]{
                DRAFT,
                SCHEDULED,
                OPEN,
                ONGOING,
                CANCELLED,
                CLOSED
        };
    }
}
