package module1;

final class ImmutableContainer {
    private final MuttableComponent component;

    public ImmutableContainer() {
        this(null);
    }

    public ImmutableContainer(MuttableComponent component) {
        this.component = component != null ? MuttableComponent.copyOf(component) : new MuttableComponent(0);
    }

    public MuttableComponent getComponent() {
        return MuttableComponent.copyOf(component);
    }

    public String toString() {
        return "Immutable container with component ID = " + component.getIdentifier();
    }
}