import java.util.HashSet;
import java.util.Set;

public class SetMission2 {
    public static void main(String[] args) {

        Set<Person> set = new HashSet<>();

        // 추가
        set.add(new Person("갓길동",11,"학생",95));
        set.add(new Person("빛길동",19,"학생",80));
        set.add(new Person("남길동",14,"학생",100));
        set.add(new Person("여길동",17,"학생",99));
        set.add(new Person("킹길동",15,"학생",56));
        set.add(new Person("남길동",14,"학생",100)); // 중복

        // 조회
        System.out.println("조회:");
        for (Person p : set) {
            System.out.println(p);
        }

        // 수정 (남길동 점수 100 → 90)
        Person target = null;
        for (Person p : set) {
            if (p.name.equals("남길동") && p.age == 14) {
                target = p;
                break;
            }
        }

        if (target != null) {
            set.remove(target);
            set.add(new Person("남길동",14,"학생",90));
        }

        System.out.println("수정 후:");
        set.forEach(System.out::println);

        // 삭제 (킹길동)
        set.remove(new Person("킹길동",15,"학생",56));

        System.out.println("삭제 후:");
        set.forEach(System.out::println);
    }
}
