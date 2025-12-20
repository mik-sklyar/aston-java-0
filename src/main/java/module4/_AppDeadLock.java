package module4;

public class _AppDeadLock {
    private static final Bag bag1 = new Bag("Пластиковый");
    private static final Bag bag2 = new Bag("Бумажный");

    public static void main(String[] args) throws InterruptedException {
        System.out.println("О, надо сделать пакет с пакетами! Хде же мои упаковщики...");

        new Thread(() -> {
            RobotPackagerRev1 robot = new RobotPackagerRev1("Рудольф", bag1, bag2);
            robot.putTheBagInTheBag();
        }).start();
        new Thread(() -> {
            RobotPackagerRev1 robot = new RobotPackagerRev1("Артур", bag2, bag1);
            robot.putTheBagInTheBag();
        }).start();

        System.out.println("Попьём кофейку пока жестяные работают.");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Дорогая, похоже у нас deadlock!");
    }
}