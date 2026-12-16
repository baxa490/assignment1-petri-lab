public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe m1 = new Microbe("Bakdaulet", "E.coli", 90, 1.0);
        Microbe m2 = new Microbe("Tiny", "E.coli", 45, 0.5);
        Microbe m3 = new Microbe("Big", "Bacillus", 35, 4.0);
        Microbe m4 = new Microbe("Bob", "Bacillus", 60, 1.5);
        Microbe m5 = new Microbe("Alex", "E.coli", 70, 2.0);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input: " + invalid);
        System.out.println();

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        dish.printReport();

        for (int i = 1; i <= 8; i++) {

            if (i <= 2) {
                dish.feedAll(10);
            }

            int added = dish.tick();

            System.out.println();
            System.out.println("New microbes: " + added);

            dish.printReport();

            int removed = dish.removeDead();

            System.out.println("Dead microbes removed: " + removed);
        }

        System.out.println();
        System.out.println("Final result:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}