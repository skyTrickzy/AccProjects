package src.app.models;

import src.app.interfaces.Repaint;

import java.util.ArrayList;
import java.util.List;

public class Executors {
    private final static List<Repaint> repaintList = new ArrayList<>();


    public void add(Repaint repaint) {
        repaintList.add(repaint);
    }

    public void execute() {
        for (Repaint a : repaintList) {
            a.execute();
        }
    }
}
