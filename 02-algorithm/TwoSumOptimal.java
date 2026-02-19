import java.util.HashMap;
import java.util.Map;

/**
 * 🦆 Two Sum 문제 - HashMap 최적화 버전
 *
 * 문제:
 * 정수 배열 nums와 정수 target이 주어졌을 때,
 * nums[i] + nums[j] == target이 되는 두 인덱스 [i, j]를 반환하시오.
 *
 * 핵심 아이디어:
 * - 각 숫자 x에 대해 (target - x)를 찾아야 함
 * - HashMap에 {값: 인덱스}를 저장하면 O(1)에 검색 가능
 */
public class TwoSumOptimal {

    /**
     * ✅ 최적화된 풀이: HashMap 사용
     *
     * 시간 복잡도: O(n)
     * 공간 복잡도: O(n)
     *
     * 장점:
     * - 배열을 한 번만 순회
     * - HashMap의 O(1) 검색 활용
     * - 큰 배열에서도 빠름
     */
    public int[] twoSum(int[] nums, int target) {
        // {값: 인덱스} 매핑 저장
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // complement가 이미 map에 있는지 확인
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            // 현재 숫자를 map에 추가
            map.put(nums[i], i);
        }

        return new int[]{};  // 해답이 없을 경우 (문제 조건상 발생하지 않음)
    }

    /**
     * 테스트 실행
     */
    public static void main(String[] args) {
        TwoSumOptimal solution = new TwoSumOptimal();

        // 테스트 케이스 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        int[] result1 = solution.twoSum(nums1, target1);
        System.out.println("Input: [2, 7, 11, 15], target = 9");
        System.out.println("Output: [" + result1[0] + ", " + result1[1] + "]");
        System.out.println("Expected: [0, 1]");
        System.out.println();

        // 테스트 케이스 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        int[] result2 = solution.twoSum(nums2, target2);
        System.out.println("Input: [3, 2, 4], target = 6");
        System.out.println("Output: [" + result2[0] + ", " + result2[1] + "]");
        System.out.println("Expected: [1, 2]");
        System.out.println();

        // 테스트 케이스 3 - 큰 배열 (빠름!)
        System.out.println("⏱️ 큰 배열 테스트 (10,000개)...");
        int[] largeNums = new int[10000];
        for (int i = 0; i < largeNums.length; i++) {
            largeNums[i] = i;
        }
        largeNums[5000] = 100;
        largeNums[8000] = 200;

        long startTime = System.nanoTime();
        int[] largeResult = solution.twoSum(largeNums, 300);
        long endTime = System.nanoTime();

        System.out.println("Output: [" + largeResult[0] + ", " + largeResult[1] + "]");
        System.out.println("소요 시간: " + (endTime - startTime) / 1_000_000.0 + "ms");
        System.out.println("✅ 훨씬 빨라요! O(n) = 10,000번 연산만");
        System.out.println();

        // 성능 비교
        System.out.println("📊 성능 비교:");
        System.out.println("- Brute Force: O(n²) = 100,000,000번");
        System.out.println("- HashMap:     O(n)  = 10,000번");
        System.out.println("→ 약 10,000배 빠름!");
    }
}
