package com.example.stockscout;

import com.example.stockscout.model.Item;
import com.example.stockscout.util.AliasResolver;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class AliasResolverTest {

    @Test
    public void testUPC() {
        List<Item> items = Arrays.asList(
                new Item("WGT-A", "Widget", "EA", 5, "123456789012")
        );

        assertNotNull(AliasResolver.resolve("123456789012", items));
    }

    @Test
    public void testEAN13() {
        List<Item> items = Arrays.asList(
                new Item("WGT-B", "Item", "EA", 5, "1234567890123")
        );

        assertNotNull(AliasResolver.resolve("1234567890123", items));
    }

    @Test
    public void testGS1() {
        List<Item> items = Arrays.asList(
                new Item("WGT-C", "GS1", "EA", 5, "12345678901234")
        );

        assertNotNull(AliasResolver.resolve("011234567890123417250101", items));
    }

    @Test
    public void testItemCode() {
        List<Item> items = Arrays.asList(
                new Item("WGT-D", "Code", "EA", 5, "abc")
        );

        assertNotNull(AliasResolver.resolve("WGT-D", items));
    }

    @Test
    public void testNotFound() {
        List<Item> items = Arrays.asList(
                new Item("WGT-E", "Code", "EA", 5, "abc")
        );

        assertNull(AliasResolver.resolve("XYZ", items));
    }
}