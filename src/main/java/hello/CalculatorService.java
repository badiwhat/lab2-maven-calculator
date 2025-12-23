package hello;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public double calculate(String expression) {
        try {
            // Використовуємо бібліотеку exp4j для обчислення
            Expression e = new ExpressionBuilder(expression).build();
            return e.evaluate();
        } catch (Exception e) {
            throw new IllegalArgumentException("Невірний вираз");
        }
    }
}