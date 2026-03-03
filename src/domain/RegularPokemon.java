package domain;

import enums.ElementalType;

public class RegularPokemon extends AbstractPokemon{
    public RegularPokemon(String name, int level, ElementalType type) {
        super(name, level, type);
    }

    @Override
    public void battleCry() {
        System.out.println("You can hear a shy battle cry. It seems to be from " + this.name + "!");
    }

    @Override
    public void performAttack() {
        System.out.println(this.name + " is about to battle!");
    }
}
