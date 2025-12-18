public class Adopter {
    private String name;
    private int age;

    public Adopter(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int  getAge() {
        return age;
    }
    public void adoptPet(Pet pet) {
        if (!pet.isAdopted()) {
            pet.adopt();
            System.out.println(name+" adopted "+pet.getName());
        }
    }
}
