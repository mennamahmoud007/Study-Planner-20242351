import java.util.ArrayList;
public class Subject {
    private String name;
    private ArrayList<Integer> sessions;

    public Subject(String name) {
        this.name = name;
        this.sessions = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public void addSession(int duration) {
        sessions.add(duration);
    }
    public int getTotalStudyTime() {
        int total = 0;
        for (int time : sessions) {
            total += time;
        }
        return total;
    }
    public int getNumberOfSessions() {
        return sessions.size();
    }
}