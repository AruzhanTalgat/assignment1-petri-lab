public class Main {
    public static void main(String[] args){
        PetriDish dish = new PetriDish("Dish A", 12);
        Microbe m1 = new Microbe("Aruzhan", "E.coli", 70, 1.0);
        Microbe m2 = new Microbe("Talgat", "E.coli", 90, 1.5);
        Microbe m3 = new Microbe("Azat", "Bacillus", 60, 0.5);
        Microbe m4 = new Microbe("Ali", "Bacillus", 85, 2.0);
        Microbe m5 = new Microbe("Nurzhan", "E.coli", 2, 10.0);
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);
        System.out.println("\nInitial dish;");
        dish.printReport();
        for(int i = 1; i <= 8; i++){
            if(i <= 3){
                dish.feedAll(15);
            }
            int daughters = dish.tick();
            System.out.println("\nTick" + i + " | daughters added: " + daughters);
            dish.printReport();
            dish.removeDead();
        }
        System.out.println("\nFINAL RESULTS");
        System.out.println(dish);
        Microbe strongest = dish.strongest();
        if(strongest != null){
            System.out.println("Strongest: " + strongest);
        }
        else{
            System.out.println("Strongest: none");
        }
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
    }
}
