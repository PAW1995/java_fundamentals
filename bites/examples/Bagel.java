package bites.examples;

import org.w3c.dom.ls.LSOutput;

public class Bagel {
    String seeds;
    String filling;
    Integer price;

    public Bagel(String seeds, String filling, Integer price) {
        this.seeds = seeds;
        this.filling = filling;
        this.price = price;
    }

    public String getSeeds() {

        return seeds;
    }

    public String getFilling() {

        return filling;
    }

    public Integer getPrice() {

        return price;
    }

    public static void main(String[] args) {
        Bagel baconBagel = new Bagel("sunflower", "bacon and avocado", 6);
        System.out.println(baconBagel.getSeeds());
        System.out.println(baconBagel.getFilling());
        System.out.println(baconBagel.getPrice());
    }
}

