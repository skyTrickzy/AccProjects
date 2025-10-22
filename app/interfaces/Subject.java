package src.app.interfaces;

import src.app.models.Event;

public interface Subject {
    void notifyObserver(Event<?> e);
    void registerObservers(Observer observer);
    void removeObservers(Observer observer);
}
