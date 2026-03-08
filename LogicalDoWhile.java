 class LogicalDoWhile {
    public static void main(String[] args) {

        int num = 1;

        do {
            // using logical AND (&&)
            if (num >= 1 && num <= 10) {
                System.out.println(num);
            }

            num++;

        } while (num <= 10 || num == 15); // logical OR (||)
    }
}