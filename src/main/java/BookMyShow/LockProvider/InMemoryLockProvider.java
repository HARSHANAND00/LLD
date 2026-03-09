package BookMyShow.LockProvider;

import java.util.concurrent.*;

public class InMemoryLockProvider implements LockProvider {

    private static class Expiry {
        long deadline;
        String userId;

        Expiry(long deadline, String userId) {
            this.deadline = deadline;
            this.userId = userId;
        }
    }

    private final ConcurrentMap<String, Expiry> locks = new ConcurrentHashMap<>();
    private final ScheduledExecutorService sweeper =
            Executors.newSingleThreadScheduledExecutor();

    public InMemoryLockProvider() {
        sweeper.scheduleAtFixedRate(this::sweep, 1, 1, TimeUnit.SECONDS);
    }

    private void sweep() {
        long now = System.currentTimeMillis();
        locks.entrySet().removeIf(e -> e.getValue().deadline <= now);
    }

    // showId:seatId
    @Override
    public boolean tryLock(String key, String userId, long ttlMs) {
        long now = System.currentTimeMillis();
        Expiry expiry = new Expiry(now + ttlMs, userId);

        return locks.compute(key, (k, v) -> {
            if (v == null || v.deadline <= now) {
                return expiry; // acquire
            }
            return v; // already locked
        }) == expiry;
    }

    @Override
    public void unlock(String key) {
        locks.remove(key);
    }

    @Override
    public boolean isLockExpired(String key) {
        Expiry expiry = locks.get(key);
        if (expiry == null) return true;
        return System.currentTimeMillis() > expiry.deadline;
    }

    @Override
    public boolean isLockedBy(String key, String userId) {
        Expiry expiry = locks.get(key);
        if (expiry == null) return false;
        if (isLockExpired(key)) {
            locks.remove(key);
            return false;
        }
        return expiry.userId.equals(userId);
    }
}

