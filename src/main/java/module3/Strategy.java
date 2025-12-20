package module3;

import java.util.Scanner;

import static java.lang.System.out;

// ActionStrategy.java
interface ActionStrategy {
    void execute();
}

// ActionContext.java
class ActionContext {
    private ActionStrategy strategy;

    public void setStrategy(ActionStrategy strategy) {
        this.strategy = strategy;
    }

    public void perform() {
        if (strategy == null) {
            throw new StrategyNotSetException();
        }
        strategy.execute();
    }

    public static class StrategyNotSetException extends IllegalStateException {
        public StrategyNotSetException() {
            super("Стратегия не установлена. Вызовите setStrategy() перед выполнением.");
        }

        public StrategyNotSetException(String message) {
            super(message);
        }
    }
}

// FileDataPerformStrategy.java
class FileDataPerformStrategy implements ActionStrategy {
    @Override
    public void execute() {
        System.out.println("[task 2] Under construction");
    }
}

// ManualDataPerformStrategy.java
class ManualDataPerformStrategy implements ActionStrategy {
    @Override
    public void execute() {
        System.out.println("[task 3] Under construction");
    }
}

// RandomDataPerformStrategy.java
class RandomDataPerformStrategy implements ActionStrategy {
    @Override
    public void execute() {
        System.out.println("[task 4] Under construction");
    }
}

class _AppStrategy {
    public static void main(String[] args) {
        out.println("Добро пожаловать в Dream-Team inc.");

        ActionContext context = new ActionContext();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            out.println("1 - устроить партию сотрудников из файла биржи труда");
            out.println("2 - устроить сотрудников по очереди вручную");
            out.println("3 - взять сотрудников из параллельной вселенной \"Рандомии\"");
            out.println("0 - отказаться от амбиций и выйти");
            out.print("Введите номер действия: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    context.setStrategy(new FileDataPerformStrategy());
                    break;
                case "2":
                    context.setStrategy(new ManualDataPerformStrategy());
                    break;
                case "3":
                    context.setStrategy(new RandomDataPerformStrategy());
                    break;
                case "0":
                    System.exit(0);
                default:
                    out.println("Неверный выбор, попробуйте снова.");
                    continue;
            }
            context.perform();
        }
    }
}






