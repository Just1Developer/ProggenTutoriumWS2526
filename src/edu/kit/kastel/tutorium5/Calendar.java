package edu.kit.kastel.tutorium5;

import java.util.List;

public class Calendar {

    List<Integer> calender;

    public static void main(String[] args) {
        args = new String[] { "Mod \" \\ " };
        Weekday day = Weekday.parseWeekday(args[0]);

        if (day == Weekday.UNKNOWN) {
            System.out.printf("Error: Unknown Weekday");
        }

        day.isOnWeekend();

        String shortName = day.getShortname();

        switch (day) {
            case MONDAY:
                System.out.printf("Its monday");
                break;
            default:
                break;
        }
    }

    /**
     * ..
     * -1 on error.
     * @param i
     * @return
     */
    public int getDoor(int i) {
        if (i < 0 || i >= calender.size()) {
            return -1;
        }

        return calender.get(i);
    }

    public int _getDoor(int i) {
        return i < 0 || i >= calender.size() ? -1 : calender.get(i);
    }

    public void emptyDoor(int door) {
        calender.set(door, 0);
    }
}
