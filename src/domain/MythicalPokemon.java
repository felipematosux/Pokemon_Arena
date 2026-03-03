package domain;

import enums.ElementalType;

public class MythicalPokemon extends AbstractPokemon{
    public MythicalPokemon(String name, int level, ElementalType type) {
        super(name, level, type);
    }

    @Override
    public void battleCry() {
        System.out.println("You can hear a LOUD ROAR. It seems to be the " + this.name + "Pokémon!");
    }

    public void levitate(){
        System.out.println(this.name + " is  levitating!");
    }

    @Override
    public void performAttack() {
        System.out.println(this.name + " is about to obliterate everything in his way! RUN");
    }
}
