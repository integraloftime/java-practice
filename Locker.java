class Locker {
    int num;
    Student person = null;

    Locker(int num) {
        this.num = num;
    }

    boolean assign(Student who) {
        if (person != null) {
            IO.println("You cannot claim locker");
            return false;
        }
        person = who;
        return true;
    }
}

class Student {
    String name;
    int lockers = 0;

    Student(String name) {
        this.name = name;
    }

    void borrow(Locker locker) {
        if (lockers >= 1) {
            IO.println("You cannot claim locker");
        } else if (locker.assign(this)) {
            lockers++ ;
            IO.println("You have claimed locker " + locker.num);
        }
    }

}

void main() {
    Locker a = new Locker(12);
    Locker b = new Locker(13);
    var names = new java.util.ArrayList<String>();
    names.add("Sam");
    names.add("Kim");

    for (String name : names) {
        IO.println(name);
    }
    IO.println(names.size());
}