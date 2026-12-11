package pl.krzysztofdebski.task11;

import com.google.common.collect.Range;
import com.google.common.collect.RangeSet;
import com.google.common.collect.TreeRangeSet;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.nio.file.Files.readAllLines;

public class Task11b {

    private static final Pattern ADD = Pattern.compile("acc = acc \\+ ([-\\d]+)");
    private static final Pattern ADD_IF = Pattern.compile("acc = acc \\+ ([-\\d]+) if acc ([><]) ([-\\d]+)");

    private static final Pattern SUB = Pattern.compile("acc = ([-\\d]+) - acc");
    private static final Pattern SUB_IF = Pattern.compile("acc = ([-\\d]+) - acc if acc ([><]) ([-\\d]+)");

    static void main() throws IOException {
        List<String> inputs = readAllLines(Path.of("src/main/resources/task11/11-t.input"));

        RangeSet<Long> values = TreeRangeSet.create();
        values.add(Range.closedOpen(2026L, 2027L));

        inputs = inputs.reversed();

        for (String input : inputs) {
            RangeSet<Long> newValues = TreeRangeSet.create();

            Matcher addIf = ADD_IF.matcher(input);
            Matcher subIf = SUB_IF.matcher(input);
            Matcher add = ADD.matcher(input);
            Matcher sub = SUB.matcher(input);

            if (addIf.matches()) {
                long constant = Long.parseLong(addIf.group(1));
                String cond = addIf.group(2);
                long condValue = Long.parseLong(addIf.group(3));

                if (">".equals(cond)) {
                    values.asRanges().forEach(range -> {
                        long low = range.lowerEndpoint();
                        long upper = range.upperEndpoint() - 1;

                        long v1 = low - constant;
                        long v2 = upper - constant;
                        long newLowValue = Math.min(v1, v2);
                        long newHighValue = Math.max(v1, v2);

                        if (newHighValue > condValue) {
                            newValues.add(Range.closedOpen(Math.max(newLowValue, condValue + 1), newHighValue + 1));
                        }

                        if (low <= condValue) {
                            if (upper <= condValue) {
                                newValues.add(range);
                            } else {
                                newValues.add(Range.closedOpen(low, condValue + 1));
                            }
                        }
                    });
                } else if ("<".equals(cond)) {
                    values.asRanges().forEach(range -> {
                        long low = range.lowerEndpoint();
                        long upper = range.upperEndpoint() - 1;

                        long v1 = low - constant;
                        long v2 = upper - constant;
                        long newLowValue = Math.min(v1, v2);
                        long newHighValue = Math.max(v1, v2);

                        if (newLowValue < condValue) {
                            newValues.add(Range.closedOpen(newLowValue, Math.min(newHighValue + 1, condValue)));
                        }

                        if (upper >= condValue) {
                            if (low >= condValue) {
                                newValues.add(range);
                            } else {
                                newValues.add(Range.closedOpen(condValue, upper + 1));
                            }
                        }
                    });
                }
            } else if (subIf.matches()) {
                long constant = Long.parseLong(subIf.group(1));
                String cond = subIf.group(2);
                long condValue = Long.parseLong(subIf.group(3));

                if (">".equals(cond)) {
                    values.asRanges().forEach(range -> {
                        long low = range.lowerEndpoint();
                        long upper = range.upperEndpoint() - 1;

                        long v1 = constant - low;
                        long v2 = constant - upper;
                        long newLowValue = Math.min(v1, v2);
                        long newHighValue = Math.max(v1, v2);

                        if (newHighValue > condValue) {
                            newValues.add(Range.closedOpen(Math.max(newLowValue, condValue + 1), newHighValue + 1));
                        }

                        if (low <= condValue) {
                            if (upper <= condValue) {
                                newValues.add(range);
                            } else {
                                newValues.add(Range.closedOpen(low, condValue + 1));
                            }
                        }
                    });
                } else if ("<".equals(cond)) {
                    values.asRanges().forEach(range -> {
                        long low = range.lowerEndpoint();
                        long upper = range.upperEndpoint() - 1;

                        long v1 = constant - low;
                        long v2 = constant - upper;
                        long newLowValue = Math.min(v1, v2);
                        long newHighValue = Math.max(v1, v2);

                        if (newLowValue < condValue) {
                            newValues.add(Range.closedOpen(newLowValue, Math.min(newHighValue + 1, condValue)));
                        }

                        if (upper >= condValue) {
                            if (low >= condValue) {
                                newValues.add(range);
                            } else {
                                newValues.add(Range.closedOpen(condValue, upper + 1));
                            }
                        }
                    });
                }
            } else if (add.matches()) {
                String group = add.group(1);
                long l = Long.parseLong(group);

                values.asRanges().forEach(range -> {
                    long low = range.lowerEndpoint();
                    long upper = range.upperEndpoint() - 1;

                    newValues.add(Range.closedOpen(low - l, upper - l + 1));
                });
            } else if (sub.matches()) {
                String group = sub.group(1);
                long l = Long.parseLong(group);

                values.asRanges().forEach(range -> {
                    long low = range.lowerEndpoint();
                    long upper = range.upperEndpoint() - 1;

                    newValues.add(Range.closedOpen(l - upper, l - low + 1));
                });
            } else {
                throw new IOException("Invalid input " + input);
            }

            values = newValues;
        }

        long result = 0;
        for (Range<Long> range : values.asRanges()) {
            result += range.upperEndpoint() - range.lowerEndpoint();
        }
        System.out.println(result);
    }
}