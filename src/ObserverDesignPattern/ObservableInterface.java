package ObserverDesignPattern;

import java.util.List;

public interface ObservableInterface {

    public void add(ObserverInterface observer);
    public void notifyObserver();
    public void remove(ObserverInterface observer);

}
