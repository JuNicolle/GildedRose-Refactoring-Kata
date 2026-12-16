package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void updateQuality_decreasesNormalItemQualityAndSellIn() {
        Item item = new Item("foo", 10, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();
        
        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

}
