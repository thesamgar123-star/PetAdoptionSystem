public class Shelter {
    private String name;
    private Pet[] pets;
    private int count;
    public Shelter(String name, int capacity) {
        this.name = name;
        pets = new Pet[capacity];
        count = 0;
    }
    public void addPet(Pet pet) {
        if (count < pets.length) {
            pets[count++] = pet;
        }
    }
    public void showPets() {
        for (int i = 0; i < count; i++) {
            System.out.println(pets[i].getName());
        }
    }
}
