package pl.krzysztofdebski.task5;

import java.util.HashSet;
import java.util.Set;

import static java.util.stream.Collectors.toSet;

public class Task5b {

    static void main() {
        Set<Long> all = new HashSet<>();
        Set<Long> current = Set.of(0L);

        do {
            current = press(current);
        } while (all.addAll(current));

        long total = all.stream().mapToLong(Long::longValue).sum();
        System.out.println(total);
    }

    private static Set<Long> press(Set<Long> nums) {
        Set<Long> result = new HashSet<>();
        nums.forEach(num -> {
            if (num == 0) {
                result.add(6L);
                result.add(3L);
                result.add(9L);
            } else {
                String s = String.valueOf(num);
                result.add(Long.parseLong(s + '6'));
                result.add(Long.parseLong(s + '3'));
                result.add(num * 9);
                result.add(num * 7);
                result.add(num / 3);
                result.add(Long.parseLong(s.replace("1", "9")));
                result.add(Long.parseLong(s.replace("0", "9")));
                result.add(Long.parseLong(Long.toOctalString(num)));
                if (num > 9L) {
                    result.add(Long.parseLong(s.substring(0, s.length() - 1)));
                }
            }
        });

        return result.stream()
                .filter(l -> l <= 9999)
                .collect(toSet());
    }
}