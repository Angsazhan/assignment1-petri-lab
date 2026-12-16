public class Main {
    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 20);

        Microbe m1 = new Microbe("Ansa", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Panso", "E.coli", 90, 1.5);
        Microbe m3 = new Microbe("Tanso", "Bacillus", 15, 0.5);
        Microbe m4 = new Microbe("Manso", "Bacillus", 25, 2.0);
        Microbe m5 = new Microbe("Lanso", "E.coli", 60, 1.0);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input -> " + invalid);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        dish.printReport();

        for (int i = 1; i <= 10; i++) {

            if (i <= 3) {
                dish.feedAll(25);
            }

            if (i == 5) {
                dish.feedAll(10);
            }

            dish.tick();

            System.out.println("\nAfter tick " + i + ":");
            dish.printReport();

            dish.removeDead();
        }

        System.out.println("\nFINAL RESULTS");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest: " + strongest);
        } else {
            System.out.println("Strongest: none");
        }

        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}