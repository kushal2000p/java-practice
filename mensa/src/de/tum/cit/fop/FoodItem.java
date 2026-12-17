package de.tum.cit.fop;

public abstract class FoodItem {
    private String name;
    private double protein;
    private double carbs;
    private double fats;

    public FoodItem(String name, double protein, double carbs, double fats) {
        this.name = name;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
    }

    public String getName() { return name; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFats() { return fats; }
}