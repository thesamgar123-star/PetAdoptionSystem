public class Main {
        public static void main(String[] args) {
        Pet p1 = new Pet("Bad","Dog", 3);
        Pet p2 = new Pet("British","Cat", 2);
        Shelter shelter = new Shelter("Killer Paws",10);
        shelter.addPet(p1);
        shelter.addPet(p2);
        Adopter adopter = new Adopter("Mateo",18);
        adopter.adoptPet(p1);
        shelter.showPets();
        if (p1.getAge() > p2.getAge()) {
            System.out.println(p1.getName() + "is older");
        } else  {
            System.out.println(p2.getName() + "is older");
        }
}
}
