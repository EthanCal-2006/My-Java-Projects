package activity_schedule;

public class Main {
    static void main() {

        Activity[] activities = {
                new Activity(1, 3),
                new Activity(2, 5),
                new Activity(3, 9),
                new Activity(5, 8),
                new Activity(6, 7),
                new Activity(8, 11),
                new Activity(9, 12),
                new Activity(11, 14),
                new Activity(13, 16),
                new Activity(15, 18),
                new Activity(17, 20),
                new Activity(4, 6),
                new Activity(7, 10),
                new Activity(10, 13),
                new Activity(12, 15),
                new Activity(14, 17),
                new Activity(16, 19),
                new Activity(18, 21),
                new Activity(20, 22),
                new Activity(21, 23),
                new Activity(22, 24),
                new Activity(23, 25)
        };

        Scheduler.makeSchedule(activities);

    }
}
