public class maina {
   
    public static void main(String[] args) {
        Lion lion = new Lion("Simba", "Roar", false);
        Animal tiger = new Animal("Tiger", "Growl");

        lion.makev();
        tiger.makev();
        System.out.println("Is the lion a pet? " + lion.isHumanPet());
    }
}

