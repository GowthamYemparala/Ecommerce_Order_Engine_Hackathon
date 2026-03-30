package service;

import java.util.*;

public class EventService {

    Queue<String> queue = new LinkedList<>();

    public void add(String e) {
        queue.add(e);
    }

    public void process() {
        while (!queue.isEmpty()) {
            String e = queue.poll();
            System.out.println("Event: " + e);
        }
    }
}