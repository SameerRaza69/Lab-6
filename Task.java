public class Task {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();
    private static final Object lockC = new Object();

    public static void main(String[] args) {

        Runnable sameer = () -> {
            synchronized (lockA) {
                System.out.println("Sameer acquired Lock A");
                synchronized (lockB) {
                    System.out.println("Sameer acquired Lock B");
                    synchronized (lockC) {
                        System.out.println("Sameer acquired Lock C");
                    }
                }
            }
            System.out.println("Sameer released all Locks");
        };

        Runnable roll035 = () -> {
            try { Thread.sleep(100); } catch (Exception e) {}
            synchronized (lockC) {
                System.out.println("035 acquired Lock A");
                synchronized (lockB) {
                    System.out.println("035 acquired Lock B");
                    synchronized (lockA) {
                        System.out.println("035 acquired Lock C");
                    }
                }
            }
            System.out.println("035 released all Locks");
        };

        Runnable thread3 = () -> {
            try { Thread.sleep(200); } catch (Exception e) {}
            synchronized (lockB) {
                System.out.println("Thread-3 acquired Lock A");
                synchronized (lockC) {
                    System.out.println("Thread-3 acquired Lock B");
                    synchronized (lockA) {
                        System.out.println("Thread-3 acquired Lock C");
                    }
                }
            }
            System.out.println("Thread-3 released all Locks");
        };

        new Thread(sameer, "Sameer").start();
        new Thread(roll035, "035").start();
        new Thread(thread3).start();
    }
}
