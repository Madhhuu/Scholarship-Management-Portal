
package com.hcl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void shouldGiveFivePercentDiscountForTenItems() {

        App calculator = new App();

        double result =
                calculator.calculateFinalPrice(1000, 10);

        assertEquals(950.0, result, 0.001);
    }

    @Test
    void shouldGiveTenPercentDiscountForMoreThanTenItems() {

        App calculator = new App();

        double result =
                calculator.calculateFinalPrice(1000, 11);

        assertEquals(900.0, result, 0.001);
    }
}
