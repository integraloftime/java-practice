int askNumber(String question, int min, int max) {
    int number = Integer.parseInt(IO.readln(question));
    while (number < min || number > max) {
        number = Integer.parseInt(IO.readln(question));
    }
    return number;
}

double tipRate(int service) {
    double tip = 0;
    if (service == 1) {
        tip = .15;
    } else if (service == 2) {
        tip = .18;
    } else if (service == 3) {
        tip = .20;
    }
    return tip;
}

void main() {
    int bill = askNumber("What is the bill amount? ", 1, Integer.MAX_VALUE);
    int service = askNumber("How was the service? (1=bad, 2=good, 3=excellent) ", 1, 3);
    double tip = bill * tipRate(service);
    IO.println("The tip is " + tip + " and the total is " + (tip+bill));
}
