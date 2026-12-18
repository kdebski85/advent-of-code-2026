package pl.krzysztofdebski.task9;

import org.apache.commons.lang3.StringUtils;
import pl.krzysztofdebski.utils.ArrayUtils;
import pl.krzysztofdebski.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static java.nio.file.Files.readAllLines;

public class Task9 {

    static void main() throws IOException {
        char[][] charsRaw = Utils.readTwoDimensionsCharArray(Path.of("src/main/resources/task9/9-t.input"));
        char[][] chars = ArrayUtils.addBorder(charsRaw, '#');

        for (int i = 0; i < 100; i++) {
            for (int y = 1; y < chars.length - 1; y++) {
                for (int x = 1; x < chars[0].length - 1; x++) {
                    if (chars[y][x] == '.') {
                        boolean leftBlocked = (chars[y][x - 1] == '#' || chars[y][x - 1] == '|' || chars[y][x - 1] == '7' || chars[y][x - 1] == 'J');
                        boolean rightBlocked = (chars[y][x + 1] == '#' || chars[y][x + 1] == '|' || chars[y][x + 1] == 'F' || chars[y][x + 1] == 'L');

                        boolean upBlocked = (chars[y - 1][x] == '#' || chars[y - 1][x] == '-' || chars[y - 1][x] == 'L' || chars[y - 1][x] == 'J');
                        boolean downBlocked = (chars[y + 1][x] == '#' || chars[y + 1][x] == '-' || chars[y + 1][x] == 'F' || chars[y + 1][x] == '7');

                        boolean leftConnect = !leftBlocked && chars[y][x - 1] != '.';
                        boolean rightConnect = !rightBlocked && chars[y][x + 1] != '.';
                        boolean upConnect = !upBlocked && chars[y - 1][x] != '.';
                        boolean downConnect = !downBlocked && chars[y + 1][x] != '.';

                        if (leftConnect) {
                            if (rightConnect) {
                                chars[y][x] = '-';
                            } else if (downConnect) {
                                chars[y][x] = '7';
                            } else if (upConnect) {
                                chars[y][x] = 'J';
                            }
                        }
                        if (leftBlocked) {
                            if (upBlocked) {
                                chars[y][x] = 'F';
                            }  else if (downBlocked) {
                                chars[y][x] = 'L';
                            } else if (rightBlocked) {
                                chars[y][x] = '|';
                            }
                        }

                        if (rightConnect) {
                            if (leftConnect) {
                                chars[y][x] = '-';
                            } else if (downConnect) {
                                chars[y][x] = 'F';
                            } else if (upConnect) {
                                chars[y][x] = 'L';
                            }
                        }
                        if (rightBlocked) {
                            if (upBlocked) {
                                chars[y][x] = '7';
                            }  else if (downBlocked) {
                                chars[y][x] = 'J';
                            } else if (leftBlocked) {
                                chars[y][x] = '|';
                            }
                        }

                        if (upConnect) {
                            if (leftConnect) {
                                chars[y][x] = 'J';
                            } else if (downConnect) {
                                chars[y][x] = '|';
                            } else if (rightConnect) {
                                chars[y][x] = 'L';
                            }
                        }
                        if (upBlocked) {
                            if (rightBlocked) {
                                chars[y][x] = '7';
                            }  else if (downBlocked) {
                                chars[y][x] = '-';
                            } else if (leftBlocked) {
                                chars[y][x] = 'F';
                            }
                        }


                        if (downConnect) {
                            if (leftConnect) {
                                chars[y][x] = '7';
                            } else if (upConnect) {
                                chars[y][x] = '|';
                            } else if (rightConnect) {
                                chars[y][x] = 'F';
                            }
                        }
                        if (downBlocked) {
                            if (rightBlocked) {
                                chars[y][x] = 'J';
                            }  else if (upBlocked) {
                                chars[y][x] = '-';
                            } else if (leftBlocked) {
                                chars[y][x] = 'L';
                            }
                        }

                    }
                }
            }
        }

        long result = 0;

        for (int y = 0; y < chars.length; y++) {
            for (int x = 0; x < chars[y].length; x++) {
                int v = 0;
                v = switch (chars[y][x]) {
                    case '|' -> 2;
                    case '-' -> 3;
                    case 'F' -> 5;
                    case '7' -> 7;
                    case 'L' -> 11;
                    case 'J' -> 13;
                    default -> 0;
                };
                result += v * (1 + (y - 1) + 1000L * (x - 1));

            }
        }


        System.out.println(ArrayUtils.toString(chars));
        System.out.println(result);
    }
}