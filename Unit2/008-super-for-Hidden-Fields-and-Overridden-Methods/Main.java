class Parent {
    int marks = 50;

       void show() {
           System.out.println("Parent.show(): marks = " + marks);
       }
}

class Child extends Parent {
    int marks = 90; // hides Parent's marks

       @Override
       void show() {
           System.out.println("Child.show(): marks = " + marks);
           System.out.println("this.marks = " + this.marks + ", super.marks = " + super.marks);
           super.show(); // run the parent's version too
       }
}

public class Main {
    public static void main(String[] args) {
        new Child().show();
    }
} // END OF PROGRAM