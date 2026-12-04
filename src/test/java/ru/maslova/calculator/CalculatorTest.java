package ru.maslova.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private Calculator calculator;
    @BeforeEach
    public void setUp(){
        calculator = new Calculator();
    }
    @Test
    @DisplayName("Сложение")
    public void addTest(){
        assertEquals(6, calculator.add(3, 3));
    }
    @Test
    @DisplayName("Вычитание")
    public void subtractionTest(){
        assertEquals(9, calculator.subtraction(13,4));
    }
    @Test
    @DisplayName("Умножение")
    public void multiplicationTest(){
        assertEquals(100, calculator.multiplication(10, 10));
    }
    @Test
    @DisplayName("Деление")
    public void divisionTest(){
        assertEquals(2, calculator.division(10, 5));
    }
    @Test
    @DisplayName("Негативный сценарий: деление на 0 выбрасывает ArithmeticException")
    public void divisionByZeroTest(){
        assertThrows(ArithmeticException.class, () -> calculator.division(5, 0));
    }
    //дополнительные тестовые сценарии:
    @ParameterizedTest(name = "{0} + {1} = {2}")
    @DisplayName("Параметризованный тест сложения")
    @CsvSource({
            "0, 0, 0",
            "1, 2, 3",
            "-5, -3, -8",
            "50, 25, 75"
    })
    public void addParameterizedTest(int a, int b, int expected){
        assertEquals(expected, calculator.add(a, b));
    }
    @Test
    @DisplayName("Если умножить число на 0, будет 0")
    public void multiplicationByZeroTest(){
        assertEquals(0, calculator.multiplication(3, 0));
    }
    @Test
    @DisplayName("Если вычесть из числа это же число, будет 0")
    public void subtractingNumberItselfTest(){
        assertEquals(0, calculator.subtraction(10, 10));
    }
    @Test
    @DisplayName("Деление числа на 1 должно возвращать само число")
    public void divisionByOneTest(){
        assertEquals(60, calculator.division(60, 1));
    }
    @Test
    @DisplayName("Целочисленное деление: дробная часть отбрасывается")
    public void fractionalPartDiscardedDuringIntegerDivisionTest(){
        assertEquals(8, calculator.division(17, 2));
    }
}
