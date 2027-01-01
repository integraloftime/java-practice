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

    boolean isFree() {
        return person == null;
    }
}

class Student {
    String name;
    int lockers = 0;

    Student(String name) {
        this.name = name;
    }

    void borrow(Locker locker) {
        if (locker == null) {
            IO.println("No lockers to claim");
        } else if (lockers >= 1) {
            IO.println("You cannot claim locker");
        } else if (locker.assign(this)) {
            lockers++ ;
            IO.println("You have claimed locker " + locker.num);
        }
    }

}

Locker findFree(java.util.ArrayList<Locker> lockers) {
    for (Locker check : lockers) {
        if (check.isFree()) {
            return check;
        }
    }
    return null;
}

void main() {
    var students = new java.util.ArrayList<Student>();
    students.add(new Student("Sam"));
    students.add(new Student("Kim"));
    students.add(new Student("Ana"));

    var lockers = new java.util.ArrayList<Locker>();
    lockers.add(new Locker(12));
    lockers.add(new Locker(13));

    students.get(0).borrow(findFree(lockers));
    students.get(1).borrow(findFree(lockers));
    students.get(2).borrow(findFree(lockers));

    for (Student s : students) {
        IO.println(s.name + " has " + s.lockers + " lockers");
    }

    var owners = new java.util.HashMap<Integer, String>();
    owners.put(12, "Sam");
    owners.put(13, "Kim");
    owners.put(12, "Ana");

    IO.println(owners.get(13));
    IO.println(owners.get(99));
    IO.println(owners.containsKey(12));
    IO.println(owners.get(12));

}