package com.codex.shinsegaeattendance;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class CalendarEvent {
    private static final String DATE = "(\\d{2})\\.(\\d{2})\\.(\\d{2})(?:\\([^)]*\\))?";
    private static final Pattern RANGE = Pattern.compile(DATE + "[-~–]" + DATE);

    static boolean isTitle(String label) {
        return label.contains("캘린더");
    }

    static boolean isActive(boolean activeBadge, boolean endedBadge, String period, LocalDate today) {
        if (endedBadge) return false;
        if (activeBadge) return true;
        if (period == null) return false;
        Matcher range = RANGE.matcher(period);
        if (!range.matches()) return false;
        try {
            return !today.isBefore(date(range, 1)) && !today.isAfter(date(range, 4));
        } catch (DateTimeException invalidDate) {
            return false;
        }
    }

    private static LocalDate date(Matcher range, int firstGroup) {
        return LocalDate.of(2000 + Integer.parseInt(range.group(firstGroup)),
                Integer.parseInt(range.group(firstGroup + 1)),
                Integer.parseInt(range.group(firstGroup + 2)));
    }
}
