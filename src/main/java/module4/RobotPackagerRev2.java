package module4;

class RobotPackagerRev2 extends RobotPackagerRev1 {

    RobotPackagerRev2(String name, Bag bag1, Bag bag2) {
        super(name, bag1, bag2);
    }

    @Override
    public void putTheBagInTheBag() {
        while (bagRight.getHolder() != bagLeft && batteryLevel > 0) {
            if (bagRight.getHolder() != this) {
                synchronized (bagRight) {
                    takeBag(bagRight);
                }
                continue;
            }
            if (bagLeft.getHolder() != this) {
                synchronized (bagLeft) {
                    takeBag(bagLeft);
                }
                continue;
            }
            putTheRightBagInTheLeftBag();
        }
        throwBag(bagLeft);
    }

    @Override
    protected void takeBag(Bag bag) {
        Object holder = bag.getHolder();
        if (holder == this) return;
        if (holder == null) {
            super.takeBag(bag);
            return;
        }
        System.out.println(this + ": Уважаемый " + holder + ", положите пожалуйста пакет \"" + bag + "\". Я подожду...");
        batteryLevel -= 10;
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


