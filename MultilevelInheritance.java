// Parent Class
class GrandParent {
    String grandParentName;

    GrandParent(String name) {
        grandParentName = name;
        System.out.println("GrandParent Constructor Called");
    }

    public void displayGrandParent() {
        System.out.println("GrandParent Name: " + grandParentName);
    }
}

// Child Class
class Parent extends GrandParent {
    String parentName;

    Parent(String gpName, String pName) {
        super(gpName);   // Calls GrandParent constructor
        parentName = pName;
        System.out.println("Parent Constructor Called");
    }

    public void displayParent() {
        System.out.println("Parent Name: " + parentName);
    }
}

// Grandchild Class
class Child extends Parent {
    String childName;

    Child(String gpName, String pName, String cName) {
        super(gpName, pName);   // Calls Parent constructor
        childName = cName;
        System.out.println("Child Constructor Called");
    }

    public void displayChild() {
        System.out.println("Child Name: " + childName);
    }
}

// Main Class
public class MultilevelInheritance {
    public static void main(String[] args) {

        Child obj = new Child("Ramesh", "Suresh", "Rahul");

        System.out.println();

        obj.displayGrandParent();
        obj.displayParent();
        obj.displayChild();
    }
}