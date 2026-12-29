class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }
}

class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }
}

void main() {
    Dog d = new Dog("Rex", "Beagle");
    IO.println(d.name + " is a " + d.breed);
}
