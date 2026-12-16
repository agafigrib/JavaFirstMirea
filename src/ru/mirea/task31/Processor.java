package ru.mirea.task31;

public class Processor {
    final int key;
    final String name;
    final double clock, bus;
    final int cache, specInt, specFp;

    public Processor(int key, String name, double clock, int cache,
                     double bus, int specInt, int specFp) {
        this.key = key;
        this.name = name;
        this.clock = clock;
        this.cache = cache;
        this.bus = bus;
        this.specInt = specInt;
        this.specFp = specFp;
    }

    public static Processor parse(String line) {
        String[] p = line.split(",");
        return new Processor(Integer.parseInt(p[0].trim()), p[1].trim(),
                Double.parseDouble(p[2].trim()), Integer.parseInt(p[3].trim()),
                Double.parseDouble(p[4].trim()), Integer.parseInt(p[5].trim()),
                Integer.parseInt(p[6].trim()));
    }

    public String toString() {
        return key + ", " + name + ", " + clock + ", " + cache
                + ", " + bus + ", " + specInt + ", " + specFp;
    }
}
