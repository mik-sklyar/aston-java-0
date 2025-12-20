package module4;

class Bag {
    final private String name;

    Bag(String name) {
        if (name != null) {
            this.name = name;
        } else {
            this.name = "Я - пакет. Могу хранить другие пакеты =)";
        }
    }

    @Override
    public String toString() {
        return name;
    }
}