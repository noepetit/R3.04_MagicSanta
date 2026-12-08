package fr.santa.magic.building;

import fr.santa.magic.character.Character;

public class ClockTower extends Building{
    public ClockTower(int area, int capacity){
            super(area, capacity);
    }

    @Override
    protected boolean canWelcome(Character c){
        return false;
    }
}
