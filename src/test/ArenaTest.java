package test;

import domain.AbstractPokemon;
import domain.MythicalPokemon;
import domain.RegularPokemon;
import enums.ElementalType;

public class ArenaTest {
    public static void main(String[] args) {
        AbstractPokemon[] pokemons = {
                new RegularPokemon("Pikachu",32, ElementalType.ELECTRIC),
                new MythicalPokemon("Mewtoo",70, ElementalType.FIRE)
        };

        for (AbstractPokemon pokemon : pokemons) {
            pokemon.battleCry();
            pokemon.performAttack();

            if(pokemon instanceof MythicalPokemon){
                ((MythicalPokemon) pokemon).levitate();
            }
            System.out.println("------------------------------------------");
        }
    }
}
