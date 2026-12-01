package no.krazyglitch.aoc2026.day1;

import no.krazyglitch.util.FileUtil;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static no.krazyglitch.util.DateUtils.getMillisSince;

public class Supplies {

    public Supplies() {
        try {
            final List<String> data = FileUtil.readInputFile(this.getClass());
            LocalDateTime start = LocalDateTime.now();
            System.out.printf("The product of the 3 most common IDs is %d%n", getSupplyProduct(data, SupplyComparison.MOST_COMMON));
            System.out.printf("Part one took %d ms\n\n", getMillisSince(start));

            start = LocalDateTime.now();
            System.out.printf("The product of the 3 least common IDs is %d%n", getSupplyProduct(data, SupplyComparison.LEAST_COMMON));
            System.out.printf("Part two took %d ms\n\n", getMillisSince(start));
        } catch (final Exception exc) {
            exc.printStackTrace();
        }
    }

    public static long getSupplyProduct(final List<String> data, final SupplyComparison supplyComparison) {
        final Map<Long, Long> idByCount = data.stream()
                .mapToLong(Long::parseLong)
                .boxed()
                .collect(Collectors.groupingBy(id -> id, Collectors.counting()));

        final Comparator<Map.Entry<Long, Long>> comparator = getSupplyComparator(supplyComparison);

        return idByCount.entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce((a, b) -> a * b)
                .getAsLong();
    }

    private static Comparator<Map.Entry<Long, Long>> getSupplyComparator(final SupplyComparison supplyComparison) {
        final Comparator<Map.Entry<Long, Long>> comparator = Map.Entry.comparingByValue();

        return switch (supplyComparison) {
            case LEAST_COMMON -> comparator;
            case MOST_COMMON -> comparator.reversed();
        };
    }

    static void main() {
        new Supplies();
    }
}

enum SupplyComparison {
    LEAST_COMMON,
    MOST_COMMON
}
