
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
        // Normal tests
        Microbe m1 = new Microbe("Test", "E.coli", 50, 1.0);

        check("constructor sets name", m1.getName().equals("Test"));
        check("constructor sets energy", m1.getEnergy() == 50);
        check("eat increases energy", m1.eat(20) && m1.getEnergy() == 70);
        check("metabolism for size 1.0", m1.metabolism() == 3);

        // Boundary tests
        Microbe m2 = new Microbe("Boundary", "E.coli", 100, 10.0);

        check("energy can be 100", m2.getEnergy() == 100);
        check("size can be 10.0", m2.getSize() == 10.0);
        check("eat does not exceed 100", m2.eat(10) && m2.getEnergy() == 100);
        check("size can be 0.5", m2.setSize(0.5) && m2.getSize() == 0.5);
        // Invalid tests
        Microbe m3 = new Microbe("", "", 150, -2);

        check("invalid name becomes microbe", m3.getName().equals("microbe"));
        check("invalid species becomes unknown", m3.getSpecies().equals("unknown"));
        check("invalid energy becomes 50", m3.getEnergy() == 50);
        check("invalid size becomes 1.0", m3.getSize() == 1.0);

        check("blank name is rejected", !m3.setName("   "));
        check("NaN size is rejected", !m3.setSize(Double.NaN));

        System.out.println("\n====================");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);

    }
}

