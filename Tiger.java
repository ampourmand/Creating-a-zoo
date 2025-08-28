public class Tiger extends Animal implements Eat, Walk {
    private int numberOfStripes = 100;
    private int speed = 50;
    private int soundOfRoar = 114;

    public Tiger() {
        super("Tiger");
    }

    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSoundOfRoar() {
        return soundOfRoar;
    }

    public void setSoundOfRoar(int soundOfRoar) {
        this.soundOfRoar = soundOfRoar;
    }

    @Override
    public void walking() {
        System.out.println(getNameOfAnimal() + ": I am walking at the speed " + getSpeed() + " mph");
    }

    @Override
    public void eatingCompleted() {
        System.out.println(getNameOfAnimal() + ": I have eaten meat");
    }
}
