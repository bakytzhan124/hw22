import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static class Config {
        public static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/myDb?user=myUser&password=myPass";
    }

    public static class Logger {
        public void log(String message, String level) {
            System.out.println(level.toUpperCase() + ": " + message);
        }
    }

    public static class DatabaseService {
        public void connect() {
            String connectionString = Config.CONNECTION_STRING;
            System.out.println("Подключение к базе: " + connectionString);
        }
    }

    public static class User {
        private String name;
        private String email;

        public User(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public void saveToDatabase() {
            System.out.println("Сохраняем пользователя " + name + " в базу");
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
    }

    public static class FileReaderService {
        public String readFile(String filePath) throws IOException {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        }
    }

    public static void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }

    public static int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }

    public static class ReportGenerator {
        public void generatePdfReport() {
            System.out.println("PDF отчет сгенерирован");
        }
    }

    public static void main(String[] args) {
        Logger logger = new Logger();
        DatabaseService db = new DatabaseService();
        FileReaderService fileReader = new FileReaderService();
        ReportGenerator reportGen = new ReportGenerator();

        logger.log("Программа стартовала", "info");

        db.connect();

        User user = new User("Ермеков Ермек", "ermek@mail.ru");
        user.saveToDatabase();

        try {
            String content = fileReader.readFile("test.txt");
            System.out.println("Содержимое файла: " + content);
        } catch (IOException e) {
            logger.log("Файл не найден", "error");
        }

        int[] numbers = {1, -2, 3, 0, 5};
        printPositiveNumbers(numbers);

        System.out.println("10 / 2 = " + divide(10, 2));
        System.out.println("10 / 0 = " + divide(10, 0));

        reportGen.generatePdfReport();

        logger.log("Программа завершена", "info");
    }
}
