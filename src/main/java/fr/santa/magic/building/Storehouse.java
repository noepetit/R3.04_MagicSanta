package fr.santa.magic.building;

import fr.santa.magic.character.Character;

public class Storehouse extends Building{
    public Storehouse(int area, int capacity){
            super(area, capacity);
    }

    @Override
    protected boolean canWelcome(Character c){
        return false;
    }
}
