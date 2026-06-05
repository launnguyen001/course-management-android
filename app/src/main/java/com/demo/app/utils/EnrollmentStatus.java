package com.demo.app.utils;

public final class EnrollmentStatus {

    private EnrollmentStatus() {
        // Prevent instantiation
    }

    public static final int AVAILABLE = 0;

    public static final int ENROLLED = 1;

    public static final int CONFLICT = 2;

    public static final int FULL = 3;
    public static final int MISSING_PREREQUISITE = 4;
}