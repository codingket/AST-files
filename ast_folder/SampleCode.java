public class SampleCode {
    public void execute(int threshold) {
        int count = 0;
        for (int i = 0; i < threshold; i++) {
            if (i == 3) {
                continue;
            }
            if (i == 8) {
                break;
            }
            count += i;
        }
        System.out.println(count);
    }
}