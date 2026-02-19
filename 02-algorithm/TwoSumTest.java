/**
 * 🦆 Two Sum 성능 비교 테스트
 *
 * Brute Force vs HashMap 성능을 직접 비교합니다.
 */
public class TwoSumTest {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("🦆 Two Sum 성능 비교 테스트");
        System.out.println("=".repeat(60));
        System.out.println();

        TwoSumBruteForce bruteForce = new TwoSumBruteForce();
        TwoSumOptimal optimal = new TwoSumOptimal();

        // 테스트 케이스들
        int[][] testCases = {
            {100, 50, 70},      // 작은 배열
            {1000, 500, 700},   // 중간 배열
            {5000, 2500, 3500}, // 큰 배열
            {10000, 5000, 7000} // 매우 큰 배열
        };

        for (int[] testCase : testCases) {
            int size = testCase[0];
            int idx1 = testCase[1];
            int idx2 = testCase[2];

            System.out.println("📊 배열 크기: " + size);
            System.out.println("-".repeat(60));

            // 테스트 배열 생성
            int[] nums = new int[size];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = i;
            }
            nums[idx1] = 1000;
            nums[idx2] = 2000;
            int target = 3000;

            // Brute Force 테스트
            long startBF = System.nanoTime();
            int[] resultBF = bruteForce.twoSum(nums.clone(), target);
            long endBF = System.nanoTime();
            double timeBF = (endBF - startBF) / 1_000_000.0;

            // Optimal 테스트
            long startOpt = System.nanoTime();
            int[] resultOpt = optimal.twoSum(nums.clone(), target);
            long endOpt = System.nanoTime();
            double timeOpt = (endOpt - startOpt) / 1_000_000.0;

            // 결과 출력
            System.out.println("❌ Brute Force: " + String.format("%.3f", timeBF) + "ms");
            System.out.println("✅ HashMap:     " + String.format("%.3f", timeOpt) + "ms");
            System.out.println("⚡ 속도 향상:    " + String.format("%.1f", timeBF / timeOpt) + "배");
            System.out.println();
        }

        System.out.println("=".repeat(60));
        System.out.println("💡 학습 포인트");
        System.out.println("=".repeat(60));
        System.out.println("1. 이중 루프(O(n²))는 배열이 커질수록 급격히 느려짐");
        System.out.println("2. HashMap을 사용하면 O(1) 검색으로 O(n) 달성");
        System.out.println("3. 공간(메모리)을 조금 쓰면 시간을 크게 절약 가능");
        System.out.println("4. Trade-off: 시간 O(n²)→O(n) / 공간 O(1)→O(n)");
    }
}
