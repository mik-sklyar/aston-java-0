package module3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Logger.java
interface Logger {
    void log(String message);
}

// ConsoleLogger.java
class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println(message);
    }
}

// LoggerDecorator.java
abstract class LoggerDecorator implements Logger {
    protected Logger logger;

    public LoggerDecorator(Logger logger) {
        this.logger = logger;
    }
}

// DetailedLogger.java
class DetailedLogger extends LoggerDecorator {
    private final String prefix;

    public DetailedLogger(Logger logger, String prefix) {
        super(logger);
        this.prefix = prefix;
    }

    @Override
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String decoratedMessage = String.format("[%s] [%s] %s", timestamp, prefix, message);
        logger.log(decoratedMessage);
    }
}

class _AppLogger {
    public static void main(String[] args) {
        Logger logger = new ConsoleLogger();
        logger = new DetailedLogger(logger, "main");

        logger.log("Приложение запущено");
        logger.log("Выполняется инициализация...");

        openTheBox();

        logger.log("– Винсент, мы довольны? – Да, мы довольны!");
    }

    public static void openTheBox() {
        Logger logger = new DetailedLogger(new ConsoleLogger(), "work");
        logger.log("Начало обработки данных");
        logger.log("Данные успешно обработаны");
    }
}
