package ra.b1.logistics;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    // 1. <=1kg, <10km
    @Test
    void shouldCalculateBasicFee() {
        double fee = calculator.calculateFee(1, 5);

        assertThat(fee).isEqualTo(50000);
    }

    // 2. >1kg nguyên, 10-50km
    @Test
    void shouldCalculateIntegerWeightAndMediumDistance() {
        double fee = calculator.calculateFee(3, 20);

        // 50000 + 20000 + 100000
        assertThat(fee).isEqualTo(170000);
    }

    // 3. Cân nặng số lẻ, >=50km
    @Test
    void shouldRoundUpFractionalWeight() {
        double fee = calculator.calculateFee(1.5, 60);

        // 50000 + 10000 + 240000
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void shouldRoundUpAnotherFractionalWeight() {
        double fee = calculator.calculateFee(2.3, 55);

        // 50000 + 20000 + 220000
        assertThat(fee).isEqualTo(290000);
    }

    // 4. Boundary 10km
    @Test
    void shouldHandleDistanceExactly10km() {
        double fee = calculator.calculateFee(1, 10);

        assertThat(fee).isEqualTo(100000);
    }

    // Boundary 50km
    @Test
    void shouldHandleDistanceExactly50km() {
        double fee = calculator.calculateFee(1, 50);

        assertThat(fee).isEqualTo(250000);
    }

    // 5. Invalid input
    @Test
    void shouldThrowExceptionForInvalidInput() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculateFee(-1, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }
}