package util;

import java.util.*;

public class LockManager {

    private static Set<Integer> locks = new HashSet<>();

    public synchronized static boolean lock(int id) {
        if (locks.contains(id)) return false;
        locks.add(id);
        return true;
    }

    public synchronized static void unlock(int id) {
        locks.remove(id);
    }
}