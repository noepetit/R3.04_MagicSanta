package fr.santa.magic.building;

import fr.santa.magic.character.Character;

public class SantaHouse extends Building{
    public SantaHouse(int area, int capacity){
            super(area, capacity);
    }

    @Override
    protected boolean canWelcome(Character c){
        return false;
    }
}
