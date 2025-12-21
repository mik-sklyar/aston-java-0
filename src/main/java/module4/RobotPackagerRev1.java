package module4;

class RobotPackagerRev1 {
    final public Bag bagRight;
    final public Bag bagLeft;
    final protected String name;
    protected int batteryLevel = 100;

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
                throwBag(bagLeft);
            }
        }
    }

    protected void takeBag(Bag bag) {
        if (batteryLevel == 0) return;
        bag.setHolder(this);
        System.out.println(this + ": взял пакет \"" + bag + "\".");
        batteryLevel -= 10;
    }

    protected void throwBag(Bag bag) {
        if (batteryLevel == 0) return;
        bag.setHolder(null);
        System.out.println(this + ": бросил пакет \"" + bag + "\".");
        batteryLevel -= 10;
    }

    protected void putTheRightBagInTheLeftBag() {
        if (batteryLevel == 0) return;
        bagRight.setHolder(bagLeft);
        System.out.println(this + ": положил пакет \"" + bagRight + "\" в пакет \"" + bagLeft + "\".");
        batteryLevel -= 10;
    }

    @Override
    public String toString() {
        return "Робот " + name;
    }
}


