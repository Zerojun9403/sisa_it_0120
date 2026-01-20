import java.util.HashSet;
import java.util.Set;

public class SetMission1 {
    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();

        // 추가
        int[] nums = {10, 20, 30, 30, 20, 40, 50, 30};
        for (int n : nums) {
            set.add(n);
        }

        // 조회
        System.out.println("조회: " + set);

        // 수정 (20 → 22)
        if (set.contains(20)) {
            set.remove(20);
            set.add(22);
        }

        System.out.println("수정 후: " + set);

        // 삭제 (30 삭제)
        set.remove(30);
        System.out.println("삭제 후: " + set);
    }
}
