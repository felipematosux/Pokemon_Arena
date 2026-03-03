package domain;

import enums.ElementalType;
import interfaces.BattleReady;

public abstract class AbstractPokemon implements BattleReady {
    protected String name;
    protected int level;
    ElementalType type;

    public AbstractPokemon(String name, int level, ElementalType type) {
        this.name = name;
        this.level = level;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Level: " + level +" | Type: " + type + " | Weakness: " + type.getWeakness();
    }

    @Override
    public void performAttack() {
        System.out.println(this.name + " is using quick-attack!");
    }

    public abstract void battleCry();

}
