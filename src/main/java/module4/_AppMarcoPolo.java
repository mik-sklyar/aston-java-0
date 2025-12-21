package module4;

public class _AppMarcoPolo {

    final static Object syncObject = new Object();
    static int orderToSay = 1;
    static boolean enough = false;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("В кино я видел отличную игру: Марко-Поло! Давайте поиграем))");

        new Thread(() -> {
            while (!enough) {
                if (orderToSay == 1) {
                    synchronized (syncObject) {
                        System.out.println("Marco");
                        orderToSay = 2;
                        sleep(500);
                    }
                }
            }
        }).start();
        new Thread(() -> {
            while (!enough) {
                if (orderToSay == 2) {
                    synchronized (syncObject) {
                        System.out.println("Polo");
                        orderToSay = 1;
                        sleep(500);
                    }
                }
            }
        }).start();

        sleep(5000);
        enough = true;
        sleep(1000);
        System.out.println("Чёт надоело, не интересная игра.");
    }

    private static void sleep(long time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
