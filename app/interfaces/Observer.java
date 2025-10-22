package src.app.interfaces;

import src.app.models.Event;

public interface Observer {
    void Update(Event<?> e);
}
