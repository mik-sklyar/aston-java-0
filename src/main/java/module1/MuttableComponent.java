package module1;

class MuttableComponent {
    private int identifier;

    public MuttableComponent(int identifier) {
        this.identifier = identifier;
    }

    public static MuttableComponent copyOf(MuttableComponent other) {
        return new MuttableComponent(other.getIdentifier());
    }

    public int getIdentifier() {
        return identifier;
    }

    public void setIdentifier(int identifier) {
        this.identifier = identifier;
    }
}
