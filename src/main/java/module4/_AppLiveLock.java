package module4;

public class _AppLiveLock {
    private static final Bag bag1 = new Bag("Пластиковый");
    private static final Bag bag2 = new Bag("Бумажный");

    public static void main(String[] args) throws InterruptedException {
        System.out.println("О, надо сделать пакет с пакетами! Где же мои упаковщики...");

        new Thread(() -> {
            new RobotPackagerRev2("Рудольф", bag1, bag2).putTheBagInTheBag();
        }).start();
        new Thread(() -> {
            new RobotPackagerRev2("Артур", bag2, bag1).putTheBagInTheBag();
        }).start();

        System.out.println("Попьём кофейку пока жестяные работают.");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("О нет, я же забыл прикрутить им распознаватели речи!");
    }
}
