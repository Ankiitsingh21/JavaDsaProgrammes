public class Box {
    int value;
}

class Test {
    static void modify(Box b) {
        b.value = 100; // modifies the object
    }

    static void reassign(Box b) {
        b = new Box(); 
        b.value = 200; // this affects only the local copy of reference
    }

    public static void main(String[] args) {
        Box box = new Box();
        box.value = 50;

        modify(box);
        System.out.println(box.value); // Output: 100 (object modified)

        reassign(box);
        System.out.println(box.value); // Output: 100 (reference not changed)
    }
}

