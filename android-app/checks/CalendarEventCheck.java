package com.codex.shinsegaeattendance;

import java.time.LocalDate;

public final class CalendarEventCheck {
    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 12, 3);
        String current = "26.12.01(화)-26.12.24(목)";
        check(CalendarEvent.isActive(false, false, current, today));
        check(!CalendarEvent.isActive(true, true, current, today));
        check(!CalendarEvent.isActive(false, false, "26.11.02(월)-26.11.30(월)", today));
        check(!CalendarEvent.isActive(false, false, "26.12.04(금)-26.12.24(목)", today));
        check(!CalendarEvent.isActive(false, false, "26.12.01(화)-26.12.32(목)", today));
        check(!CalendarEvent.isActive(false, false, null, today));
        check(CalendarEvent.isActive(true, false, null, today));
        check(CalendarEvent.isActive(false, false, current, LocalDate.of(2026, 12, 24)));
        check(CalendarEvent.isTitle("A Wishful Holiday 어드벤트 캘린더"));
        check(!CalendarEvent.isTitle("뷰티 기프트 페어 샘플링 응모 이벤트"));
        System.out.println("Calendar event checks passed");
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }
}
