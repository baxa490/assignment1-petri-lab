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

        Microbe m1 = new Microbe("Bob", "E.coli");

        check("Default constructor",
                m1.getEnergy() == 50 && m1.getSize() == 1.0);

        m1.eat(20);

        check("Eating increases energy",
                m1.getEnergy() == 70);

        Microbe m2 = new Microbe("Alex", "E.coli", 90, 1.5);

        check("Metabolism", m2.metabolism() == 5);

        Microbe daughter = m2.divide();

        check("Division",
                daughter != null
                && m2.getEnergy() == 45
                && daughter.getEnergy() == 45
                && daughter.getGeneration() == 2);

        PetriDish dish = new PetriDish("Test Dish", 5);

        check("Add microbe",
                dish.add(m1) && dish.get(0) == m1);

        Microbe m3 = new Microbe("Test", "Bacillus", 90, 1.0);

        PetriDish dish2 = new PetriDish("Division Dish", 5);

        dish2.add(m3);

        check("Tick and division",
                dish2.tick() == 1
                && dish2.getCount() == 2
                && dish2.getTickNumber() == 1);

        Microbe dead = new Microbe("Dead", "E.coli", 0, 1.0);

        dead.live();

        dish.add(dead);

        check("Remove dead",
                dish.removeDead() == 1
                && dish.getCount() == 1
                && dish.get(0) == m1);

        check("Strongest and average energy",
                dish.strongest() == m1
                && dish.averageEnergy() == 70.0);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);

        boolean initiallyAlive = zero.isAlive();

        zero.live();

        check("Zero energy boundary",
                initiallyAlive && !zero.isAlive());

        Microbe boundary = new Microbe("Boundary", "E.coli", 80, 1.0);

        check("Division at energy 80",
                boundary.canDivide());

        m1.eat(Integer.MAX_VALUE);

        check("Maximum energy",
                m1.getEnergy() == 100);

        check("Size boundaries",
                m1.setSize(0.5) && m1.setSize(10.0));

        PetriDish full = new PetriDish("Full", 1);

        Microbe parent = new Microbe("Parent", "E.coli", 90, 1.0);

        full.add(parent);

        check("Division in full dish",
                full.tick() == 0
                && parent.getEnergy() == 43
                && full.getCount() == 1);

        Microbe invalid = new Microbe("", null, 500, -3);

        check("Invalid constructor values",
                invalid.getName().equals("microbe")
                && invalid.getSpecies().equals("unknown")
                && invalid.getEnergy() == 50
                && invalid.getSize() == 1.0);

        check("Invalid setters",
                !invalid.setName("")
                && !invalid.setSize(Double.NaN)
                && !invalid.setSize(-5));

        check("Invalid food",
                !invalid.eat(-10)
                && !dead.eat(20));

        PetriDish invalidDish = new PetriDish("", -5);

        check("Invalid dish values",
                invalidDish.getLabel().equals("dish")
                && invalidDish.getCapacity() == 10
                && !invalidDish.add(null)
                && invalidDish.get(-1) == null);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}