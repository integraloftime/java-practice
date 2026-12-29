void main() {
    String answer = IO.readln("Your birth year? ");
    int year = Integer.parseInt(answer);
    int age = 2026-year;
    IO.println("You turn " + age + " in 2026.");
}
