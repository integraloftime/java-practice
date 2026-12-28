void printPrimes(int n) {
    boolean[] crossedOff = new boolean[n + 1];
    for (int i = 2; i <= n; i++) {

        if (!crossedOff[i]) {
            for (int j = 2 * i; j <= n; j += i) {
                crossedOff[j] = true;
            }
            IO.print(i + " ");
        }
    }

}

int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

String toBinary(int n) {
    String result = "";
    if (n == 0) {
        return "0";
    }
    while (n > 0) {
        result = (n % 2) + result;
        n /= 2;
    }
    return result;
}

void main() {
    boolean running = true;
    while (running) {
        switch (IO.readln("Choose an option:\n1. Primes up to n\n2. GCD\n3. Convert to binary\n0. Quit")) {
            case "1" -> {
                int n = Integer.parseInt(IO.readln("Enter a number: "));
                printPrimes(n);
                IO.println();
            }
            case "2" -> {
                int a = Integer.parseInt(IO.readln("Enter first number: "));
                int b = Integer.parseInt(IO.readln("Enter second number: "));
                IO.println("GCD: " + gcd(a, b));
            }
            case "3" -> {
                int num = Integer.parseInt(IO.readln("Enter a number: "));
                IO.println("Binary: " + toBinary(num));
            }
            case "0" -> {
                running = false;
                IO.println("Goodbye");
            }
            default -> IO.println("Invalid option.");
        }
    }
}
