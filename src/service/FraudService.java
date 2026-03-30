package service;

import java.util.*;

public class FraudService {

    Map<Integer, List<Long>> map = new HashMap<>();

    public boolean check(int userId) {
        long now = System.currentTimeMillis();

        map.putIfAbsent(userId, new ArrayList<>());
        map.get(userId).add(now);

        long count = map.get(userId)
                .stream()
                .filter(t -> now - t < 60000)
                .count();

        return count >= 3;
    }
}