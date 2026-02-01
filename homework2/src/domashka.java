public class Main {
//Использование общих конфигурационных настроек
    public static void main(String[] args) {
        DatabaseService databaseService = new DatabaseService();
        LoggingService loggingService = new LoggingService();

        databaseService.connect();
        loggingService.log("Приложение запущено");
    }
}

class AppConfig {
    public static final String CONNECTION_STRING =
            "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
}

class DatabaseService {

    public void connect() {
        String connectionString = AppConfig.CONNECTION_STRING;
        System.out.println("Подключение к БД");

    }
}

class LoggingService {

    public void log(String message) {
        String connectionString = AppConfig.CONNECTION_STRING;
        System.out.println("Лог: " + message);

    }
}
