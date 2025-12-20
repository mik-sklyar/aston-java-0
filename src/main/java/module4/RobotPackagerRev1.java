package module4;

class RobotPackagerRev1 {
    final public Bag bagRight;
    final public Bag bagLeft;
    final private String name;

    RobotPackagerRev1(String name, Bag bag1, Bag bag2) {
        this.name = name;
        this.bagRight = bag1;
        this.bagLeft = bag2;
    }

    public void putTheBagInTheBag() {
        synchronized (bagRight) {
            takeBag(bagRight);
            synchronized (bagLeft) {
                takeBag(bagLeft);
                putTheRightBagInTheLeftBag();
            }
        }
    }

    private void takeBag(Bag bag) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Робот " + name + ": взял пакет \"" + bag + "\".");
    }

    private void putTheRightBagInTheLeftBag() {
        System.out.println("Робот " + name + ": кладу пакет \"" + bagRight + "\" в пакет \"" + bagLeft + "\".");
    }
}


