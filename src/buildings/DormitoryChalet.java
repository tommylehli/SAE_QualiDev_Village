package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;

public class DormitoryChalet extends Building {
    private Sex allowedGender;
    
    public DormitoryChalet(String name, double area, int capacity, Cleanliness cleanliness, Sex allowedGender) {
        super(
            name,
            area,
            capacity,
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            false);
        this.allowedGender = allowedGender;
    }

    public Sex getAllowedGender() {
        return allowedGender;
    }

    public void setAllowedGender(Sex allowedGender) {
        this.allowedGender = allowedGender;
    }

    @Override
    protected boolean canHost() {
        return true;
    }

    @Override
    protected boolean canAccept(Character character) {
        if (!(character instanceof Humanoid)) {
            return false;
        }
        if (allowedGender != null) {
            Sex characterGender = character.getSex();
            if (characterGender == null || !(allowedGender == characterGender)) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void performActivity(Character character) {
        character.restChar();
        System.out.println(character + " se repose dans le chalet " + getName());
    }
}
