/**
 * 🦆 Two Sum 문제 - Brute Force 버전
 *
 * 문제:
 * 정수 배열 nums와 정수 target이 주어졌을 때,
 * nums[i] + nums[j] == target이 되는 두 인덱스 [i, j]를 반환하시오.
 *
 * 제약:
 * - 같은 요소를 두 번 사용할 수 없음
 * - 정확히 하나의 해답만 존재함
 *
 * 예시:
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [0, 1]
 * 설명: nums[0] + nums[1] = 2 + 7 = 9
 */
public class TwoSumBruteForce {

    /**
     * ❌ 비효율적인 풀이: 이중 루프
     *
     * 시간 복잡도: O(n²)
     * 공간 복잡도: O(1)
     *
     * 문제점:
     * - 큰 배열에서 시간 초과 발생
     * - LeetCode 제출 시 Time Limit Exceeded
     */
    public int[] twoSum(int[] nums, int target) {
        // 모든 조합을 확인
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};  // 해답이 없을 경우 (문제 조건상 발생하지 않음)
    }

    /**
     * 테스트 실행
     */
    public static void main(String[] args) {
        TwoSumBruteForce solution = new TwoSumBruteForce();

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

        // 테스트 케이스 3 - 큰 배열 (느림!)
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
        System.out.println("❌ 너무 느려요! O(n²) = 100,000,000번 연산");
    }
}
