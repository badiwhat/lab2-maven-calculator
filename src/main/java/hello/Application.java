package hello;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    @Autowired
    private CalculatorService calculatorService;

    @GetMapping("/")
    public String home(@RequestParam(value = "expression", required = false) String expression) {
        String result = "";

        // Якщо користувач щось ввів, рахуємо
        if (expression != null && !expression.isEmpty()) {
            try {
                double calcResult = calculatorService.calculate(expression);
                result = "Результат: " + calcResult;
            } catch (Exception e) {
                result = "Помилка: " + e.getMessage();
            }
        }

        // Повертаємо HTML сторінку українською
        return "<h1>Лабораторна робота 2 - Калькулятор</h1>" +
                "<form action='/' method='GET'>" +
                "  Введіть вираз: <input type='text' name='expression' placeholder='2+2*2' value='" + (expression == null ? "" : expression) + "'>" +
                "  <button type='submit'>Обчислити</button>" +
                "</form>" +
                "<h2>" + result + "</h2>";
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}