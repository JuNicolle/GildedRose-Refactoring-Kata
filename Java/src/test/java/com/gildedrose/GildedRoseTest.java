package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de caractérisation : ils figent le comportement actuel de updateQuality.
 */
class GildedRoseTest {

    private static final String NORMAL = "Elixir of the Mongoose";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";

    @ParameterizedTest(name = "sellIn {0}, quality {1} -> sellIn {2}, quality {3}")
    @CsvSource({
            "10, 20,  9, 19",
            " 1, 20,  0, 19",
            " 0, 20, -1, 18",
            "-1, 20, -2, 18",
            "10,  0,  9,  0",
            " 0,  1, -1,  0",
            " 0,  0, -1,  0",
            "10, 60,  9, 59"
    })
    void article_normal(int sellIn, int quality, int expectedSellIn, int expectedQuality) {
        assertUpdate(NORMAL, sellIn, quality, expectedSellIn, expectedQuality);
    }

    @ParameterizedTest(name = "sellIn {0}, quality {1} -> sellIn {2}, quality {3}")
    @CsvSource({
            "10, 20,  9, 21",
            " 1, 20,  0, 21",
            " 0, 20, -1, 22",
            "-1, 20, -2, 22",
            "10, 49,  9, 50",
            "10, 50,  9, 50",
            " 0, 49, -1, 50",
            " 0, 50, -1, 50"
    })
    void aged_brie(int sellIn, int quality, int expectedSellIn, int expectedQuality) {
        assertUpdate(AGED_BRIE, sellIn, quality, expectedSellIn, expectedQuality);
    }

    @ParameterizedTest(name = "sellIn {0} -> inchangé")
    @CsvSource({"10", "0", "-1"})
    void sulfuras_ne_change_jamais(int sellIn) {
        assertUpdate(SULFURAS, sellIn, 80, sellIn, 80);
    }

    @ParameterizedTest(name = "sellIn {0}, quality {1} -> sellIn {2}, quality {3}")
    @CsvSource({
            "15, 20, 14, 21",
            "11, 20, 10, 21",
            "10, 20,  9, 22",
            " 6, 20,  5, 22",
            " 5, 20,  4, 23",
            " 1, 20,  0, 23",
            " 0, 20, -1,  0",
            "-1, 20, -2,  0",
            "11, 50, 10, 50",
            "10, 49,  9, 50",
            " 5, 48,  4, 50",
            " 5, 49,  4, 50",
            " 5, 50,  4, 50"
    })
    void backstage_passes(int sellIn, int quality, int expectedSellIn, int expectedQuality) {
        assertUpdate(BACKSTAGE, sellIn, quality, expectedSellIn, expectedQuality);
    }

    @Test
    void chaque_article_est_mis_a_jour_independamment() {
        Item[] items = {new Item(NORMAL, 5, 7), new Item(AGED_BRIE, 2, 0)};

        new GildedRose(items).updateQuality();

        assertEquals(NORMAL + ", 4, 6", items[0].toString());
        assertEquals(AGED_BRIE + ", 1, 1", items[1].toString());
    }

    private static void assertUpdate(String name, int sellIn, int quality,
                                     int expectedSellIn, int expectedQuality) {
        Item item = new Item(name, sellIn, quality);

        new GildedRose(new Item[]{item}).updateQuality();

        assertEquals(name, item.name);
        assertEquals(expectedSellIn, item.sellIn, "sellIn");
        assertEquals(expectedQuality, item.quality, "quality");
    }
}
