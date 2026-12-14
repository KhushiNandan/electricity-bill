
package com.example.maven_bill;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AppTest {

    App app = new App();

    @Test
    public void testBillForFirstSlab() {
        assertEquals(250, app.calculateBill(100));
    }

    @Test
    public void testBillForSecondSlab() {
        assertEquals(400, app.calculateBill(150));
    }

    @Test
    public void testBillForThirdSlab() {
        assertEquals(800, app.calculateBill(250));
    }

    @Test
    public void testBillForZeroUnits() {
        assertEquals(50, app.calculateBill(0));
    }

    @Test
    public void testNegativeUnits() {
        assertThrows(IllegalArgumentException.class,
                () -> app.calculateBill(-10));
    }

    @Test
    public void testGenerateBill() {
        String result = app.generateBill("C101", "Rahul", 100);

        assertTrue(result.contains("Customer ID: C101"));
        assertTrue(result.contains("Customer Name: Rahul"));
        assertTrue(result.contains("Total Bill: Rs. 250.0"));
    }
}
