
public class SampleCode2 {
    public void execute(int n) {
        int product = 1;
        int i = 1;

        while (i <= n) {
            product *= i;
            i++;
        }

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            System.out.println(product);
        }
    }
}
