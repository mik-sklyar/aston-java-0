package module4;

import java.util.Objects;

class Bag {
    final private String name;

    private Object holder;

    Bag(String name) {
        this.name = Objects.requireNonNullElse(name, "Я - пакет. Могу хранить другие пакеты =)");
    }

    public Object getHolder() {
        return holder;
    }

    public void setHolder(Object value) {
        holder = value;
    }

    @Override
    public String toString() {
        return name;
    }
}