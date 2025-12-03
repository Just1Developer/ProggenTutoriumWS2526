package edu.kit.kastel.tutorium5;

public enum Weekday {
    MONDAY("Mo", false),
    TUESDAY("Di", false),
    WEDNESDAY("Mi", false),
    THURSDAY("Do", false),
    FRIDAY("Fr", false),
    SATURDAY("Sa", true),
    SUNDAY("So", true),
    UNKNOWN("", false);

    private final String shortName;
    private final boolean isOnWeekend;

    Weekday(String shortName, boolean isOnWeekend) {
        this.shortName = shortName;
        this.isOnWeekend = isOnWeekend;
    }

    public String getShortname() {
        return this.shortName;
    }

    public boolean isOnWeekend() {
        return isOnWeekend;
    }

    public static Weekday parseWeekday(String shortName) {
        for (Weekday day : Weekday.values()) {
            if (day.getShortname().equals(shortName)) {
                return day;
            }
        }
        return UNKNOWN;
    }
}
