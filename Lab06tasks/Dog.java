public class Dog extends Animal {
    private String breed;

    // constructor
    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age);
        this.breed = breed;
    }
// getter
    public String getBreed() {
        return breed;
    }
// setter
    public void setBreed(String breed) {
        this.breed = breed;
    }
// toString
    public String toString() {
        return "Dog -> Name: " + getAnimalName() +
               ", Owner: " + getOwnerName() +
               ", Age: " + getAge() +
               ", Breed: " + breed;
    }
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Dog))
            return false;

        Dog d = (Dog) obj;

        if (super.equals(d) && this.breed.equals(d.breed))
            return true;

        return false;
    }
} 
    

