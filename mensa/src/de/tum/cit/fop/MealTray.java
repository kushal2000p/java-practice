package de.tum.cit.fop;

import java.util.ArrayList;
import java.util.List;

public class MealTray<T extends FoodItem> {
    private List<T> items;
    private Double maxProtein;

    public MealTray(Double maxProtein) {
        this.items = new ArrayList<>();
        this.maxProtein = maxProtein;
    }

    public List<T> getItems() {
        return items;
    }

    public void addFood(T food) throws MacroLimitExceededException {
        double totalProtein = 0.0;

        for (T item : items) {
            totalProtein += item.getProtein();
        }

        if (totalProtein + food.getProtein() > maxProtein) {
            throw new MacroLimitExceededException("Protein limit exceeded!");

        }

        items.add(food);
    }
}