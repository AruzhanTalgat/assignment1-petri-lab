public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;
    public static void check(String name, boolean condition){
        if(condition){
            passed++;
            System.out.println("[OK] " + name);
        }
        else{
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
    public static void run(){
        passed = 0;
        failed = 0;
        System.out.println("\n===== PETRI LAB TESTS =====");
        Microbe m = new Microbe("Alpha", "E.coli", 50, 1.0);
        check("Constructor name", m.getName().equals("Alpha"));
        check("Conctructor species", m.getSpecies().equals("E.coli"));
        check("Initial energy", m.getEnergy() == 50);
        check("Initial generation", m.getGeneration() == 1);
        check("Initial alive", m.isAlive());
        check("Eat food", m.eat(20) && m.getEnergy() == 70);
        check("Energy limit", m.eat(100) && m.getEnergy() == 100);
        check("Set name", m.setName("Beta") && m.getName().equals("Beta"));
        check("Invalid size", !m.setSize(-5));
        Microbe dead = new Microbe("Dead", "Bacillus", 2, 1.0);
        dead.live();
        check("Death", !dead.isAlive());
        Microbe parent = new Microbe("Parent", "E.coli", 100, 1.0);
        Microbe child = parent.divide();
        check("Division", child != null);
        check("Generation", child != null && child.getGeneration() == 2);
        PetriDish dish = new PetriDish("Test dish", 5);
        check("Add microbe", dish.add(m));
        check("Count microbes", dish.getCount() == 1);
        check("Count alive", dish.countAlive() == 1);
        check("Strongest", dish.strongest() == m);
        dish.add(dead);
        check("Remove dead", dish.removeDead() == 1);

        System.out.println("\nResults: " + passed + " passed, " + failed + " failed");
    }
    public static void main(String[] args) {
        run();
    }
}
