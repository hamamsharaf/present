import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // نقرأ عدد الأصدقاء
        int n = scanner.nextInt();

        // ننشئ مصفوفة لتخزين المعلومات
        int[] arr = new int[n];

        // نقرأ البيانات
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // ننشئ مصفوفة للإجابة
        int[] result = new int[n];

        // نحل المسألة
        for (int i = 0; i < n; i++) {
            int giver = i + 1;       // الذي أعطى
            int receiver = arr[i];    // الذي أخذ

            // نحط في النتيجة أن المستقبل أخذ من المعطي
            result[receiver - 1] = giver;
        }

        // نطبع النتيجة
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        scanner.close();
    }
}