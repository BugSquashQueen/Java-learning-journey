
class Main {
    public static void main(String[] args) {


        for (int i = 10; i <= 100; i++) {

            int temp = i;
            int copy = 0;
            int sum = 0;

            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;

            }


            if (sum == 7) {
                System.out.println(i);
            }
        }
    }
}