package module1;

class _AppModule1 {
    public static void main(String[] args) {

        var component = new MuttableComponent(25);
        var container = new ImmutableContainer(component);

        container.getComponent().setIdentifier(13);
        System.out.println(container);
    }
}
