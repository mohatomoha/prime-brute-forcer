public class prime {
    public static boolean isprime(int a){
        // skips over all of the even numbers SUPER fast
        if (a % 2 == 0 && a != 2) {
            return false;
        }
        // the 2 case so it doesnt break in the next loop
        else if (a == 2) {
            return true;
        }
        // that ends our freebie. sigh
        else {
            for (int i = 3; i <= Math.ceil(Math.sqrt(a)); i+= 2) {
                if (a % i == 0 ) {
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int nth_prime = 100000;
        int primes_seen = 0;
        int curr_num = 2;
        double ratio = 0;
        System.out.println("starting check.");
        float start_time = System.nanoTime();

        while (primes_seen < nth_prime) {
            if (isprime(curr_num) == true) {
                primes_seen += 1;
            }
            curr_num += 1;
        }
        curr_num -= 1;
        ratio = (double) primes_seen/curr_num;
        System.out.println(curr_num + " is prime. primes seen: " + primes_seen + ". % of primes within N: " + ratio);
        System.out.println("time: " + (System.nanoTime() - start_time)/1000000000 + " seconds.");
        System.out.println("avg time it takes to check 1 prime per second: " + ((System.nanoTime() - start_time)/1000000000)/(primes_seen) + " seconds");
    }
}

// 0.10 seconds to calculate the 100 thousandth prime
// 3.25 seconds to calculate the 1 millionth prime
// 109.50 seconds to calculate the 10 millionth prime

// assuming that N = nth_prime and C = avg_check_prime_time,
// every time that N is multiplied by 10, C triples (approximately)
// the relationship may grow faster or slower but this is an estimate
// i wouldn't like to find out for N = 100,000,000 as it would take at least an hour

// the margin of error for time approximations is about 10-20%