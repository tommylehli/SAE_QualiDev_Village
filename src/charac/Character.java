package charac;

import buildings.Building;
import misc.Food;
import java.util.Random;

public abstract class Character {
    private String name;
    private Sex sex;
    private int age;
    private int hunger;
    private int energy;
    private int magic;
    private boolean noisy;
    private boolean resting;

    public Character(String name, Sex sex, int age) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.noisy = false;
        this.resting = false;
        this.hunger = 100;
        this.energy = 100;
        this.magic = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        if (hunger < this.hunger)
            this.hunger = Math.max(hunger, 0);
        else
            this.hunger = Math.min(hunger, 100);
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        if (energy < this.energy)
            this.energy = Math.max(energy, 0);
        else
            this.energy = Math.min(energy, 100);
    }

    public int getMagic() {
        return magic;
    }

    public void setMagic(int magic) {
        if (magic < this.magic)
            this.magic = Math.max(magic, 0);
        else
            this.magic = Math.min(magic, 100);
    }

    public void restChar(int time) {
        //time -> en minute, multiple de 10
        this.resting = true;
        setEnergy(this.energy+(time/5));
    }

    public boolean getNoisy(){
        return this.noisy;
    }

    public void setNoisy(boolean noisy){
        this.noisy = noisy;
    }

    public boolean getResting(){
        return this.resting;
    }
    public void setResting(boolean resting){
        this.resting = resting;
    }

    public void increaseMagic(int amount){
        setMagic(getMagic()+amount);
    }

    public void decreaseMagic(int amount){
        setMagic(getMagic()-amount);
    }
    
    public void increaseHunger(int amount){
        setHunger(getHunger()+amount);
    }

    public void decreaseHunger(int amount){
        setHunger(getHunger()-amount);
    }

    public void increaseEnergy(int amount){
        setEnergy(getEnergy()+amount);
    }

    public void decreaseEnergy(int amount){
        setEnergy(getEnergy()-amount);
    }


    public void eatFood(Food food) {
        setHunger(food.getNutritionalValue());
    }

    public void isNoisy(){
        if (noisy){
            emitSound();
        }
    }

    public void randomlyModifyState(Random random) {
        switch (random.nextInt(3)) {
            case 0 -> decreaseHunger(random.nextInt(20) + 1);
            case 1 -> decreaseEnergy(random.nextInt(20) + 1);
            default -> setNoisy(random.nextBoolean());
        }
    }

    public abstract void emitSound();
    public abstract void moveChar(Building building);
    public abstract void restoreChar();
    }
