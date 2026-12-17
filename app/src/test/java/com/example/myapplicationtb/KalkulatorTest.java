package com.example.myapplicationtb;

import junit.framework.TestCase;

import org.junit.Test;

public class KalkulatorTest extends TestCase {

    @Test
    public void testPierwiastek() {
        assertEquals(2.0, Kalkulator.pierwiastek(4));
    }
    @Test
    public void testPierwiastek5() {
        assertEquals(2.236, Kalkulator.pierwiastek(5));
    }
    @Test
    public void testPierwiastek1() {
        assertEquals(1.0 , Kalkulator.pierwiastek(1));
    }
    @Test
    public void testPierwiastek05() {
        assertEquals(0.707 , Kalkulator.pierwiastek(0.5));
    }
}