public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Ruslana", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 10, 0.5));
        dish.add(new Microbe("Rex", "S.aureus", 60, 2.0));
        dish.add(new Microbe("Luna", "S.aureus", 20, 3.0));
        dish.add(new Microbe("Coco", "B.subtilis", 50, 1.0));

        System.out.println("Start:");
        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            System.out.println();
            if (t == 4) {
                System.out.println(">> Feeding everyone: +30 energy");
                dish.feedAll(30);
            }

            int born = dish.tick();
            System.out.println("Tick " + t + ": " + born + " new daughter(s)");
            dish.printReport();

            if (t == 3) {
                int removed = dish.removeDead();
                System.out.println(">> removeDead(): removed " + removed);
                dish.printReport();
            }
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
    }
}