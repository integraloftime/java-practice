enum MemberType {
    STUDENT, FACULTY, ALUMNI
}

record Author(String name, int birthYear) {}

interface Item {
    boolean checkOut(Member who);
    boolean giveBack(Member who);
}

class LibraryItem implements Item {
    protected String title;
    private Member borrower = null;

    LibraryItem(String title) {
        this.title = title;
    }

    String describe() {
        return title;
    }

    @Override
    public String toString() {
        return describe();
    }

    public boolean checkOut(Member who) {
        if (borrower != null) {
            IO.println(title + " is already out.");
            return (false);
        }
        borrower = who;
        IO.println("You borrowed " + describe());
        return (true);

    }

    public boolean giveBack(Member who) {
        if (borrower != who) {
            IO.println("You cannot give back");
            return (false);

        }
        borrower = null;
        return true;
    }
}

class Book extends LibraryItem {
    private Author author;

    Book(String title, Author author) {
        super(title);
        this.author = author;
    }

    @Override
    String describe() {
        return title + " by " + author.name();
    }

}

class DVD extends LibraryItem {
    private int minutes;

    DVD(String title, int minutes) {
        super(title);
        this.minutes = minutes;
    }

    @Override
    String describe() {
        return title + " runtime: " + minutes + " min";
    }
}

class VideoGame extends LibraryItem {
    private String platform;

    VideoGame(String title, String platform) {
        super(title);
        this.platform = platform;
    }

    @Override
    String describe() {
        return title + " on " + platform;
    }
}

class Member {
    private String name;
    private int booksHeld = 0;
    private MemberType type;
    private static int nextId = 1;
    private int id;

    Member(String name, MemberType type) {
        this.name = name;
        this.type = type;
        this.id = nextId;
        nextId++;
    }

    int limit() {
        return switch (type) {
            case STUDENT -> 2;
            case FACULTY -> 5;
            case ALUMNI -> 1;
        };
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + type + "), " + booksHeld + " of " + limit() + " items";
    }

    void borrow(Item item) {
        if (booksHeld >= limit()) {
            IO.println("You may only check out " + limit() + " books at a time");
        } else if (item.checkOut(this)) {
            booksHeld += 1;
        }

    }

    void returnBook(Item item) {
        if (item.giveBack(this)) {
            booksHeld -= 1;
        }
    }

}

void main() {
    Author x = new Author("Jane Austen", 1775);
    Author y = new Author("Jane Austen", 1775);
    IO.println(x == y);
    IO.println(x.equals(y));

    Book a = new Book("Emma", x);
    DVD d = new DVD("Spirited Away", 125);
    VideoGame n = new VideoGame("Animal Crossing", "Switch");
    Member ben = new Member("Ben", MemberType.STUDENT);
    Member ana = new Member("Ana", MemberType.FACULTY);

    ben.borrow(a);
    ben.borrow(d);
    ben.borrow(n);
    ben.returnBook(a);
    ben.returnBook(d);
    ana.borrow(d);
    ana.borrow(a);
    ana.borrow(n);
    IO.println(a);
    IO.println(d);
    IO.println(n);
    IO.println(ben);
    IO.println(ana);
}
