public class Animal {
    private String animalName;
    private String ownerName;
    private int age;

// constructor
    public Animal(String animalName, String ownerName, int age) {
        this.animalName = animalName;
        this.ownerName = ownerName;
        setAge(age);
    }
// getters
    public String getAnimalName() {
        return animalName;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public int getAge() {
        return age;
    }
// setters
    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }
// toString
    public String toString() {
        return "Name: " + animalName + ", Owner: " + ownerName + ", Age: " + age;
    }
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (!(obj instanceof Animal))
            return false;

        Animal a = (Animal) obj;

        if (this.age == a.age &&
            this.animalName.equals(a.animalName) &&
            this.ownerName.equals(a.ownerName))
            return true;
        return false;
    }
}