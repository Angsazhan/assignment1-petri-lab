public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        Microbe m1 = new Microbe("anso", "E.coli", 50, 1.0);

        check("normal constructor", m1.getEnergy() == 50);
        check("normal name", m1.getName().equals("Bob"));
        check("normal species", m1.getSpecies().equals("E.coli"));

        Microbe m2 = new Microbe("tanso", "Bacillus", 0, 0.5);

        check("zero energy is valid", m2.getEnergy() == 0);
        check("minimum size is valid", m2.getSize() == 0.5);
        check("zero energy starts alive", m2.isAlive());

        Microbe m3 = new Microbe("", "E.coli", 150, -2);

        check("invalid name replaced", m3.getName().equals("microbe"));
        check("invalid energy replaced", m3.getEnergy() == 50);
        check("invalid size replaced", m3.getSize() == 1.0);

        Microbe m4 = new Microbe("Manso", "E.coli", 90, 1.0);

        check("eat increases energy", m4.eat(5) && m4.getEnergy() == 95);
        check("energy capped at 100", m4.eat(1000) && m4.getEnergy() == 100);
        check("cannot divide with insufficient energy", !new Microbe("Weak", "E.coli", 50, 1.0).canDivide());

        Microbe m5 = new Microbe("Parent", "E.coli", 90, 1.0);
        Microbe daughter = m5.divide();

        check("division creates daughter", daughter != null);
        check("parent energy halved", m5.getEnergy() == 45);
        check("daughter energy correct", daughter != null && daughter.getEnergy() == 45);
        check("daughter generation correct", daughter != null && daughter.getGeneration() == 2);

        Microbe m6 = new Microbe("Weak", "Bacillus", 1, 10.0);
        m6.live();

        check("microbe dies from metabolism", !m6.isAlive());
        check("dead microbe energy is zero", m6.getEnergy() == 0);

        PetriDish dish = new PetriDish("Test", 2);

        check("dish accepts microbe", dish.add(new Microbe("A", "E.coli")));
        check("dish accepts second microbe", dish.add(new Microbe("B", "Bacillus")));
        check("dish rejects third microbe", !dish.add(new Microbe("C", "E.coli")));
        check("dish count is two", dish.getCount() == 2);
        check("invalid index returns null", dish.get(-1) == null);

        dish.removeDead();

        check("empty dish has zero average", new PetriDish("Empty", 5).averageEnergy() == 0.0);

        System.out.println("\n--------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("--------------------");
    }
}