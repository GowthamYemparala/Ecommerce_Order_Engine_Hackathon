package service;

import java.time.LocalDateTime;
import java.util.*;

public class LogService {

    private static List<String> logs = new ArrayList<>();

    public static void log(String msg) {
        String log = "[" + LocalDateTime.now() + "] " + msg;
        logs.add(log);
        System.out.println(log);
    }

    public static void showLogs() {
        logs.forEach(System.out::println);
    }
}