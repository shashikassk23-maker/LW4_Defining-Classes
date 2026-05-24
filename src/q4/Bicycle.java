package q4;

class Owner {

    String ownerName;
    String phoneNo;

    // No-Arg Constructor
    Owner() {
        ownerName = "Unknown";
    }

    // Parameterized Constructor
    Owner(String name, String num) {
        ownerName = name;
        phoneNo = num;
    }
}

public class Bicycle {

    // Owner object
    Owner owner;

    // No-Arg Constructor
    public Bicycle() {
        owner = new Owner();
    }

    // Parameterized Constructor
    public Bicycle(Owner owner) {
        this.owner = owner;
    }

    public static void main(String[] args) {

        Owner owner1 =
                new Owner("Kamal", "0771234567");

        Bicycle bike = new Bicycle(owner1);

        System.out.println("Owner Name: "
                + bike.owner.ownerName);

        System.out.println("Phone Number: "
                + bike.owner.phoneNo);
    }
}