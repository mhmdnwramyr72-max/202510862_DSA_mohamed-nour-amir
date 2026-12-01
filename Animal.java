public class Animal {
    private String animalName;
    private String animalSound;

    public Animal() {
    }

    public Animal(String animalName, String animalSound) {
        this.animalName = animalName;
        this.animalSound = animalSound;
    }

    public String getAnimalName() {
        return animalName;
    }

    public String getAnimalSound() {
        return animalSound;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public void setAnimalSound(String animalSound) {
        this.animalSound = animalSound;
    }

    public void makev() {
        System.out.println(animalName + " says " + animalSound);
    }
}
