void printPrimes(int n) {
    boolean[] isCrossed = new boolean[n + 1];
    for (int i = 2; i <= n; i++) {
        if (!isCrossed[i]) {
            for (int j = i * i; j <= n; j += i) {
                isCrossed[j] = true;
            }
            IO.print(i + " ");
        }
    }
}

void main() {
    printPrimes(100);
}