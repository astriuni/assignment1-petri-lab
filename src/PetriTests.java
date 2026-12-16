
public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        System.out.println("=== Normal cases ===");

        Microbe a = new Microbe("A", "E.coli");
        check("short constructor: energy 50, size 1.0, gen 1, alive",
                a.getEnergy() == 50 && a.getSize() == 1.0 && a.getGeneration() == 1 && a.isAlive());

        Microbe b = new Microbe("B", "E.coli", 50, 1.0);
        check("eat(20) returns true and energy becomes 70", b.eat(20) && b.getEnergy() == 70);

        Microbe c = new Microbe("C", "E.coli", 50, 1.0);
        c.live();
        check("live() burns metabolism: 50 -> 47", c.getEnergy() == 47);

        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe daughter = bob.divide();
        check("divide(): parent keeps 45, daughter Bob-g2 has gen 2 and energy 45",
                daughter != null && bob.getEnergy() == 45 && daughter.getEnergy() == 45
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Dish", 5);
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 10, 0.5));
        check("add() works: count is 2", dish.getCount() == 2);

        int born = dish.tick();
        check("tick(): one daughter born, count 3, tickNumber 1",
                born == 1 && dish.getCount() == 3 && dish.getTickNumber() == 1);

        dish.feedAll(10);
        check("feedAll(10) feeds the first microbe: 43 -> 53", dish.get(0).getEnergy() == 53);

        System.out.println();
        System.out.println("=== Boundary cases ===");

        Microbe full = new Microbe("Full", "E.coli", 95, 1.0);
        full.eat(50);
        check("energy is capped at 100", full.getEnergy() == 100);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);
        check("energy 0 is valid and microbe is alive", zero.getEnergy() == 0 && zero.isAlive());
        zero.live();
        check("energy 0 microbe dies on first live()", !zero.isAlive());

        check("energy 80 can divide", new Microbe("M", "E", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("M", "E", 79, 1.0).canDivide());

        check("size 0.5 and 10.0 are valid",
                new Microbe("M", "E", 50, 0.5).getSize() == 0.5
                        && new Microbe("M", "E", 50, 10.0).getSize() == 10.0);

        check("metabolism: size 1.0 -> 3, 1.5 -> 5, 2.0 -> 6",
                new Microbe("M", "E", 50, 1.0).metabolism() == 3
                        && new Microbe("M", "E", 50, 1.5).metabolism() == 5
                        && new Microbe("M", "E", 50, 2.0).metabolism() == 6);

        PetriDish tiny = new PetriDish("Tiny", 1);
        check("capacity 1: first add is true, second (full) is false",
                tiny.add(new Microbe("X", "E")) && !tiny.add(new Microbe("Y", "E")));

        check("capacity 1 and 100 are valid",
                new PetriDish("D", 1).getCapacity() == 1 && new PetriDish("D", 100).getCapacity() == 100);

        System.out.println();
        System.out.println("=== Invalid cases ===");

        check("blank name becomes \"microbe\"", new Microbe("   ", "E.coli").getName().equals("microbe"));
        check("null species becomes \"unknown\"", new Microbe("A", null).getSpecies().equals("unknown"));

        check("energy -5 and 101 become 50",
                new Microbe("M", "E", -5, 1.0).getEnergy() == 50
                        && new Microbe("M", "E", 101, 1.0).getEnergy() == 50);

        check("size NaN and 10.1 become 1.0",
                new Microbe("M", "E", 50, Double.NaN).getSize() == 1.0
                        && new Microbe("M", "E", 50, 10.1).getSize() == 1.0);

        Microbe d = new Microbe("D", "E.coli", 50, 1.0);
        check("eat(0) and eat(-5) return false, energy unchanged",
                !d.eat(0) && !d.eat(-5) && d.getEnergy() == 50);

        check("setName(\"  \") is false, name unchanged", !d.setName("  ") && d.getName().equals("D"));
        check("setSize(11) is false, size unchanged", !d.setSize(11) && d.getSize() == 1.0);

        Microbe dead = new Microbe("Dead", "E.coli", 0, 1.0);
        dead.live();
        check("dead microbe cannot eat", !dead.eat(10));

        PetriDish bad = new PetriDish(null, 0);
        check("null label becomes \"dish\", capacity 0 becomes 10",
                bad.getLabel().equals("dish") && bad.getCapacity() == 10);
        check("add(null) is false", !bad.add(null));
        check("get(5) on empty dish is null", bad.get(5) == null);
        check("strongest() on empty dish is null, averageEnergy() is 0.0",
                bad.strongest() == null && bad.averageEnergy() == 0.0);

        PetriDish rd = new PetriDish("RD", 5);
        rd.add(new Microbe("Dying", "E.coli", 0, 1.0));
        rd.add(new Microbe("Live", "E.coli", 50, 1.0));
        rd.tick();
        int removed = rd.removeDead();
        check("removeDead(): 1 removed, count 1, no gaps",
                removed == 1 && rd.getCount() == 1
                        && rd.get(0).getName().equals("Live") && rd.get(1) == null);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}