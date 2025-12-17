public class pet {
    private String name;
    private String type;
    private int age;

    public pet(String name, String type, int age) {
        this.name = name;
        this.type = type;
        this.age = age;

    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getAge() {
        return age;
    }

    private boolean adopted;

    public boolean isAdopted() {
        return adopted;
    }

    public void adopt() {
        adopted = true;
    }
}