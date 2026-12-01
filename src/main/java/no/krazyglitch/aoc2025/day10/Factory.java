package no.krazyglitch.aoc2025.day10;

import no.krazyglitch.util.FileUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static no.krazyglitch.util.DateUtils.getMillisSince;

public class Factory {

    private static final Pattern CONFIGURATION_PATTERN = Pattern.compile("\\[([.#]+)] (.*) \\{([\\d,]+)}");

    public Factory() {
        try {
            final List<String> data = FileUtil.readInputFile(this.getClass());
            LocalDateTime start = LocalDateTime.now();
            //System.out.printf("The product of the three largest circuits is %d%n", calculateCircuitsNewer(data, 1000));
            System.out.printf("Part one took %d ms\n\n", getMillisSince(start));

            start = LocalDateTime.now();
            //System.out.printf("The product of the two last X coordinates is %d%n", frazzled(data));
            System.out.printf("Part two took %d ms\n\n", getMillisSince(start));
        } catch (final Exception exc) {
            exc.printStackTrace();
        }
    }

    private static Configuration parseConfiguration(final String data) {
        final Matcher matcher = CONFIGURATION_PATTERN.matcher(data);
        if (!matcher.matches()) {
            throw new IllegalArgumentException(String.format("Input %s does not match given pattern", data));
        }

        return null;
    }

    private record Button(int bitmask) {}

    private record Machine(List<Button> buttons) {}

    private record Configuration(int target, Machine machine, List<Integer> joltages) {}

    static void main() {
        new Factory();
    }
}
