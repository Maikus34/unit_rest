import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Проверка сложения положительных чисел")
    void testAdd_positiveNumbers_success() {
        // given:
        int a = 5;
        int b = 4;
        int expected = 9;

        // when:
        int result = calculator.add(a, b);

        // then:
        assertEquals(expected, result, "5 + 4 должно быть 9");
    }

    @Test
    @DisplayName("Проверка сложения отрицательных чисел")
    void testAdd_negativeNumbers_success() {
        // given:
        int a = -5;
        int b = -3;
        int expected = -8;

        // when:
        int result = calculator.add(a, b);

        // then:
        assertEquals(expected, result, "-5 + (-3) должно быть -8");
    }

    @Test
    @DisplayName("Проверка сложения с нулем")
    void testAdd_withZero_success() {
        // given:
        int a = 10;
        int b = 0;

        // when:
        int result = calculator.add(a, b);

        // then:
        assertEquals(a, result, "10 + 0 должно быть 10");
        assertEquals(b, calculator.add(0, 0), "0 + 0 должно быть 0");
    }

    @Test
    @DisplayName("Проверка вычитания положительных чисел")
    void testSubtract_positiveNumbers_success() {
        // given:
        int a = 10;
        int b = 4;
        int expected = 6;

        // when:
        int result = calculator.subtract(a, b);

        // then:
        assertEquals(expected, result, "10 - 4 должно быть 6");
    }
}
