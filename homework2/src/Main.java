public class Main {
//Использование параметризованных методов
    public static void main(String[] args) {
        Logger logger = new Logger();

        logger.logError("Ошибка подключения к базе данных");
        logger.logWarning("Мало свободной памяти");
        logger.logInfo("Приложение успешно запущено");
    }
}

class Logger {

    public void log(LogLevel level, String message) {
        System.out.println(level + ": " + message);
    }

    public void logError(String message) {
        log(LogLevel.ERROR, message);
    }

    public void logWarning(String message) {
        log(LogLevel.WARNING, message);
    }

    public void logInfo(String message) {
        log(LogLevel.INFO, message);
    }
}

enum LogLevel {
    ERROR,
    WARNING,
    INFO
}
