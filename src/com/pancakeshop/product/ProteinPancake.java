package com.pancakeshop.product;

public class ProteinPancake extends Pancake {

    private int proteinGrams;

    public ProteinPancake(String name, double basePrice, int pieces, int proteinGrams) {
        super(name, basePrice, pieces);
        setProteinGrams(proteinGrams);
    }

    public int getProteinGrams() {
        return proteinGrams;
    }

    public final void setProteinGrams(int proteinGrams) {
        if (proteinGrams <= 0) {
            throw new IllegalArgumentException("Protein must be more than 0");
        }
        this.proteinGrams = proteinGrams;
    }

    @Override
    public String getBatterStyle() {
        return proteinGrams + " g protein batter";
    }
}
