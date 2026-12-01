package no.krazyglitch.aoc2026.day1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuppliesTest {

    private static final List<String> DATA = Arrays.stream(("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """).split("\n"))
            .toList();

    @Test
    void getMostCommonSupplyProduct() {
        final long result = Supplies.getSupplyProduct(DATA, SupplyComparison.MOST_COMMON);
        assertEquals(186276, result);
    }

    @Test
    void getLeastCommonSupplyProduct() {
        final long result = Supplies.getSupplyProduct(DATA, SupplyComparison.LEAST_COMMON);
        assertEquals(193050, result);
    }
}