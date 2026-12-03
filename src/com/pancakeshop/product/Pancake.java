package com.pancakeshop.product;

public abstract class Pancake implements PancakeComponent {

    private String name;
    private double basePrice;
    private int pieces;

    public Pancake(String name, double basePrice, int pieces) {
        setName(name);
        setBasePrice(basePrice);
        setPieces(pieces);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name.trim();
    }

    public double getBasePrice() {
        return basePrice;
    }

    public final void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Price must be more than 0");
        }
        this.basePrice = basePrice;
    }

    public int getPieces() {
        return pieces;
    }

    public final void setPieces(int pieces) {
        if (pieces <= 0) {
            throw new IllegalArgumentException("Pieces must be more than 0");
        }
        this.pieces = pieces;
    }

    public abstract String getBatterStyle();

    @Override
    public String getDescription() {
        return name + " (" + pieces + " pcs, " + getBatterStyle() + ")";
    }

    @Override
    public double getPrice() {
        return basePrice;
    }
}
