
public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("My Petri Dish", 12);

        Microbe m1 = new Microbe("Aiym", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 15, 10.0);
        Microbe m3 = new Microbe("Luna", "Salmonella", 60, 2.0);
        Microbe m4 = new Microbe("Max", "Salmonella", 70, 1.5);
        Microbe m5 = new Microbe("Tiny", "E.coli", 30, 0.5);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        System.out.println("Initial state:");
        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            if (i == 3 || i == 5) {
                dish.feedAll(10);
            }

            int born = dish.tick();

            System.out.println("\nAfter tick " + i);
            System.out.println("Daughters added: " + born);

            dish.printReport();

            int removed = dish.removeDead();
            System.out.println("Dead microbes removed: " + removed);
        }
        System.out.println("\n=== Final results ===");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest microbe: " + strongest);
        } else {
            System.out.println("No living microbes.");
        }

        System.out.println("Average energy: " +
                String.format("%.1f", dish.averageEnergy()));
    }

}
