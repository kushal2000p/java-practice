package de.tum.cit.fop;

import java.util.List;

public class MensaAnalytics {

    public static Double calculateTotalCarbs(
            List<? extends FoodItem> items) {

        double totalCarbs = 0.0;

        for (FoodItem item : items) {
            totalCarbs += item.getCarbs();
        }

        return totalCarbs;
    }

    public static <T extends FoodItem> void processTray(
            MealTray<T> tray, T food) {

        try {
            tray.addFood(food);
            System.out.println("Item added successfully.");
        } catch (MacroLimitExceededException e) {
            System.out.println("Macro limit reached: " + e.getMessage());
        } finally {
            System.out.println("Tray processing finished.");
        }
    }
}