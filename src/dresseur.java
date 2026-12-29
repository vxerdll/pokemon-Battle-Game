package src;
public class dresseur {

    private String name;
    private pokemon pokemon;

    public dresseur(String name, pokemon pokemon){
        this.name = name;
        this.pokemon = pokemon;
    }

    public String getName() {
        return name;
    }

    public pokemon getPokemon() {
        return pokemon;
    }
}

