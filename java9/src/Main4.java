public class Main4 {
    public static void main(String[] args) {
        Animal animal = new Dog2();

        animal.makeSound();

        if (animal instanceof Dog2) {
            Dog2 dog = (Dog2) animal;
            dog.fetch();
        }
    }
}
