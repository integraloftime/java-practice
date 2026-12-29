int total(int[] bills) {
    int sum = 0;
    for (int i = 0; i < bills.length; i++) {
        sum += bills[i];
    }
    return sum;
}

int largest(int[] bills) {
    int max = bills[0];
    for (int i = 1; i < bills.length; i++) {
        if (bills[i] > max) {
            max = bills[i];
        }
    }
    return max;
}

void main() {
    int[] bills = {47, 82, 15, 120};
    IO.println("Total: " + total(bills) + ", Largest: " + largest(bills));
}