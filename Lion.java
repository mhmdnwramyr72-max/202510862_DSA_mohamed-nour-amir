
    public class Lion extends Animal {
    private boolean humanPet;

    public Lion() {
    }

    public Lion(String animalName, String animalSound, boolean humanPet) {
        super(animalName, animalSound);
        this.humanPet = humanPet;
    }

    public boolean isHumanPet() {
        return humanPet;
    }

    public void setHumanPet(boolean humanPet) {
        this.humanPet = humanPet;
    }

   
    public void makev() {
        System.out.println("The lion " + getAnimalName() + " roars: " + getAnimalSound());
    }
}


