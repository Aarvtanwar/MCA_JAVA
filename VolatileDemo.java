public class VolatileDemo {
    volatile boolean flag = false;

    public static void main(String[] args) {
        VolatileDemo obj = new VolatileDemo();

        Thread writer = new Thread(() -> {
            try {
                Thread.sleep(1000);
                obj.flag = true;
                System.out.println("Flag set to true");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread reader = new Thread(() -> {
            while (!obj.flag) {
                // waiting for flag to become true
            }
            System.out.println("Flag detected as true");
        });

        writer.start();
        reader.start();
    }
}

