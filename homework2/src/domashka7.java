public class Main {
//Добавление ненужных методов и функций
    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        generator.generateReport("PDF");
    }
}
class ReportGenerator {

    public void generateReport(String format) {
        System.out.println("Генерация отчета в формате: " + format);

    }
}
