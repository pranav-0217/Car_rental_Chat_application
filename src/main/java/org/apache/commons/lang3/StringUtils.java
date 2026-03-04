package org.apache.commons.lang3;

/**
 * Minimal subset of Apache Commons Lang StringUtils used by this project.
 * This is included so the project can compile without external jars.
 */
public final class StringUtils {

    private StringUtils() {}

    /** Split on whitespace (one or more). Returns null if input is null. */
    public static String[] split(String str) {
        if (str == null) return null;
        str = str.trim();
        if (str.isEmpty()) return new String[0];
        return str.split("\\s+");
    }

    /**
     * Split with a max number of parts. This matches the behavior needed in ServerWorker:
     * StringUtils.split(line, null, 3) should split on whitespace into at most 3 tokens,
     * so the message body can contain spaces.
     */
    public static String[] split(String str, String separatorChars, int max) {
        if (str == null) return null;
        if (max <= 0) return split(str);
        str = str.trim();
        if (str.isEmpty()) return new String[0];

        // Only whitespace split is needed for this project (separatorChars == null)
        if (separatorChars != null) {
            // Fallback: treat provided separators as a regex character class.
            String regex = "[" + java.util.regex.Pattern.quote(separatorChars) + "]+";
            return str.split(regex, max);
        }

        // Split on whitespace, but limit parts to max
        String[] parts = str.split("\\s+", max);
        return parts;
    }
}
