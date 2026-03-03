package enums;

public enum ElementalType {
    FIRE("Water"),
    WATER("Electric"),
    GRASS("Fire"),
    ELECTRIC("Grass");

    private final String weakness;

    ElementalType(String weakness) {
        this.weakness = weakness;
    }

    public String getWeakness() {
        return weakness;
    }
}
