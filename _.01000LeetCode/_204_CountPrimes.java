
class _204_CountPrimes {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        boolean[] prime = new boolean[n];
        // Initially mark all numbers as prime
        for (int i = 2; i < n; i++) {
            prime[i] = true;
        }
        // Sieve of Eratosthenes
        for (int i = 2; i * i < n; i++) {

            if (prime[i]) {
                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }
        // Count prime numbers
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }
        return count;
    }
}