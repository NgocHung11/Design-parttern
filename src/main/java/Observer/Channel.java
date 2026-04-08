package Observer;

import java.util.ArrayList;
import java.util.List;

public class Channel {
    private List<Observer> list = new ArrayList<>();

    public void subscribe(Observer o) {
        list.add(o);
    }

    public void notifyAllUsers(String msg) {
        for (Observer o : list) {
            o.update(msg);
        }
    }
}
