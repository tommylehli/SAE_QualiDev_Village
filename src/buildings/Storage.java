package buildings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import charac.Character;

public class Storage extends Building {
    private int maxTotalQuantity;
    private Map<String, Integer> foodStock;


    public Storage(String name, double area, int capacity, Cleanliness cleanliness, int maxTotalQuantity, Map<String, Integer> foodMap) {
        super(
            name, 
            area, 
            0, 
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            false);

        this.maxTotalQuantity = Math.max(0, maxTotalQuantity);
        this.foodStock = new HashMap<>();
    }

    public int getMaxTotalQuantity() {
        return maxTotalQuantity;
    }

    public void setMaxTotalQuantity(int maxTotalQuantity) {
        this.maxTotalQuantity = Math.max(0, maxTotalQuantity);
    }

    public Map<String, Integer> getFoodStock() {
        return new HashMap<>(foodStock);
    }

    public int getTotal() {
        int total = 0;
        for (int quantity : foodStock.values()) {
            total += quantity;
        }
        return total;
    }

    public boolean addFood(String foodType, int quantity) {
        if (foodType == null || quantity <= 0) {
            return false;
        }
        int total = getTotal();
        if (total + quantity > maxTotalQuantity) {
            System.out.println("Capacité de stockage dépassée");
            return false;
        }
        String normalizedFood = foodType.trim().toLowerCase();
        foodStock.put(normalizedFood, foodStock.getOrDefault(normalizedFood, 0) + quantity);
        return true;
    }

    @Override
    protected boolean canHost() {
        return false;
    }

    @Override
    protected boolean canAccept(Character character) {
        return false;
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println("Personne n'entre dans ce batiment");
    }

    @Override 
    public boolean maintain() {
        System.out.println("Ce batiment n'a pas besoin d'entretien.");
        return false;
    }

    @Override
    public void informations() {
        super.informations();
        System.out.println("Stockage de nourriture : " + getTotal() + " / " + maxTotalQuantity);
        if (foodStock.isEmpty()) {
            System.out.println("Nourriture stockée : aucune");
        } else {
            System.out.println("Nourriture stockée :");
            for (Map.Entry<String, Integer> entry : foodStock.entrySet()) {
                System.out.println("  - " + entry.getKey() + " : " + entry.getValue());
            }
        }
    }
}