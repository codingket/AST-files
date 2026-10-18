
public class SampleCode {
    public void execute(int n) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        System.out.println(sum);
    }
}
