package com.github.gianlucampos.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.experimental.UtilityClass;

@UtilityClass
public class FileNameParser {

    private static final Pattern MONTH_PATTERN = Pattern.compile("(\\d{4}-\\d{2})");

    public String extractMonth(String fileName) {
        Matcher matcher = MONTH_PATTERN.matcher(fileName);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid file name: " + fileName);
        }

        return matcher.group(1);
    }
}
