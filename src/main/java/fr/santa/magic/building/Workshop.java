package fr.santa.magic.building;

import fr.santa.magic.character.Humanoid;
import fr.santa.magic.character.Character;

public class Workshop extends Building{
    public Workshop(int area, int capacity){
        super(area, capacity);
    }

    @Override
    protected boolean canWelcome(Character c){
        return c instanceof Humanoid;
    }
}
