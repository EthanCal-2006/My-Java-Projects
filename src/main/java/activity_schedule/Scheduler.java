package activity_schedule;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Scheduler {
    public static void makeSchedule(Activity[] activities) {
        ArrayList<Activity> selected = new ArrayList<>();

        Arrays.sort(activities, Comparator.comparingInt(Activity :: getEnd)); //? sort by end time

        Activity lastActivity = activities[0];//? choose activity with smallest end time
        selected.add(lastActivity);

        for (int i = 1; i < activities.length; i++) {
            if (activities[i].getStart() >= lastActivity.getEnd()) {
                selected.add(activities[i]);
                lastActivity = activities[i];
            }
        }

        System.out.println("Selected activities: ");
        for (int i = 0; i < selected.size(); i++) {
            System.out.println("Activity: (" + selected.get(i).getStart() + ", " + selected.get(i).getEnd() + ")");
        }
        System.out.println("Maximum number of activities: " + selected.size());

    }
}
