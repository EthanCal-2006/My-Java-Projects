package activity_schedule;

import lombok.Data;

@Data
public class Activity {
    int start, end;
    int time;

    public Activity(int start, int end) {
        this.end = end;
        this.start = start;
        this.time = end - start;
    }
}
