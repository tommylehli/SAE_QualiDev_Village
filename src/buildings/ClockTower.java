package buildings;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import charac.Character;

public class ClockTower extends Building {
    private int totalMagic;
    private LocalTime time;

    public ClockTower(String name, double area, int capacity, Cleanliness cleanliness, int totalMagic) {
        super(
            name, 
            area, 
            0, 
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            false);

        this.totalMagic = Math.max(0, totalMagic);
        this.time = LocalTime.now();
    }

    public int getTotalMagic() {
        return totalMagic;
    }

    public void setTotalMagic(int totalMagic) {
        this.totalMagic = totalMagic;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void addMagic(int amount) {
        this.totalMagic = Math.max(0, totalMagic + amount);
    }

    @Override 
    public void informations() {
        super.informations();
        System.out.println("Magie totale du village : " + totalMagic);
        System.out.println("Heure actuelle : " + time.format(DateTimeFormatter.ofPattern("HH:mm")));
    }

    @Override
    protected boolean canHost() {
        return false;
    }

    @Override
    protected boolean canAccept(Character character) {
        return false;
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println("Personne n'entre dans ce batiment");
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
