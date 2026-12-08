package fr.santa.magic.building;

import fr.santa.magic.character.Character;
import fr.santa.magic.character.Humanoid;

public class ToyShop extends Building{
    public ToyShop(int area, int capacity){
        super(area, capacity);
    }

    @Override
    protected boolean canWelcome(Character c){
        return c instanceof Humanoid;
    }
}
