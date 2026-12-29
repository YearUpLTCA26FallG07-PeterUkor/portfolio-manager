package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Portfolio implements Valuable {
    private String name;
    private String owner;
    private List<Valuable> assets;

    // constructor
    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    // calculate the total value of all assets
    @Override
    public double getValue() {
        double value = 0;

        for (Valuable asset : assets) {
            value += asset.getValue();
        }
        return value;
    }

    public Valuable getMostValuable() {
        // return null is list is empty
        if (assets.isEmpty()) {
            return null;
        }

        // set mostValuable to the first item for comparison
        Valuable mostValuable = assets.get(0);
        for (Valuable asset : assets) {
            if (asset.getValue() > mostValuable.getValue()) {
                mostValuable = asset;
            }
        }

        return mostValuable;
    }

    public Valuable getLeastValuable() {
        // if asset is empty return null
        if (assets.isEmpty()) {
            return null;
        }

        // set leastValuable to the first item for comparison
        Valuable leastValuable = assets.get(0);
        for (Valuable asset : assets) {
            if (asset.getValue() < leastValuable.getValue()) {
                leastValuable = asset;
            }
        }
        return leastValuable;
    }
}
