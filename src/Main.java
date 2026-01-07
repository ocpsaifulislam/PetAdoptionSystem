public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Charlie", 3, "Golden Retriever");
        Cat cat = new Cat("Jebu", 2, "Persian");
        Owner owner = new Owner("Saiful Islam", "Dhaka, Bangladesh");
        owner.adoptPet(dog);
        owner.adoptPet(cat);
        System.out.println("\n--- Dog Info ---");
        dog.makeSound();
        dog.feed();
        dog.play();
        System.out.println("\n--- Cat Info ---");
        cat.makeSound();
        cat.feed();
        cat.play();
        System.out.println("\n--- Details ---");
        System.out.println(dog);
        System.out.println(cat);
        System.out.println("\nOwner: " + owner.getName());
        System.out.println("Address: " + owner.getAddress());
        System.out.println("Total Pets Adopted: " + owner.getPetsAdopted());
    }
}