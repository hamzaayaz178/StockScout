package com.example.stockscout.util;

import com.example.stockscout.model.Item;

import java.util.List;

public class AliasResolver {

    public static Item resolve(
            String input,
            List<Item> items
    ) {

        String normalizedInput =
                parseGs1(input.trim());

        for (Item item : items) {

            // Match item code
            if (item.itemCode.equalsIgnoreCase(
                    normalizedInput
            )) {

                return item;
            }

            // Match aliases
            String[] aliases =
                    item.aliases.split(",");

            for (String alias : aliases) {

                if (alias.trim().equalsIgnoreCase(
                        normalizedInput
                )) {

                    return item;
                }
            }
        }

        return null;
    }

    public static String parseGs1(String input) {

        // Example:
        // 01012345678901281725010110LOT123

        if (input.startsWith("01")
                && input.length() >= 16) {

            return input.substring(2, 16);
        }

        return input;
    }
}