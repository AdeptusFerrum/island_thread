package main.java.com.island.animals.herbivores;

import main.java.com.island.animals.Herbivore;
import java.util.Map;

public class Deer extends Herbivore {
    public Deer() {
        super("Олень", 300, 20, 4, 50, Map.of("Растения", 100));
    }
}