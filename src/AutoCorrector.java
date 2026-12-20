import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class AutoCorrector {
    private static final Locale RU_LOCALE = Locale.forLanguageTag("ru-RU");

    private static final int RU_ICASE = Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
    private static final Pattern JI_SHI = Pattern.compile("([жш])(ы)", RU_ICASE);
    private static final Pattern CHA_SHA = Pattern.compile("([чщ])(я)", RU_ICASE);
    private static final Pattern CHU_SHU = Pattern.compile("([чщ])(ю)", RU_ICASE);
    private static final Pattern DOUBLE_CAPS_CYRILLIC = Pattern.compile("^[А-ЯЁ]{2}[а-яё]{2,}$");

    private static final Map<String, String> TYPOS = Map.ofEntries(
            Map.entry("привте", "привет"),
            Map.entry("првиет", "привет"),
            Map.entry("превет", "привет"),
            Map.entry("ппривет", "привет"),

            Map.entry("пожалуста", "пожалуйста"),
            Map.entry("пажалуста", "пожалуйста"),
            Map.entry("пажалуйста", "пожалуйста"),
            Map.entry("пожалуйтса", "пожалуйста"),

            Map.entry("програма", "программа"),
            Map.entry("прграмма", "программа"),
            Map.entry("прогармма", "программа"),
            Map.entry("праграмма", "программа"),

            Map.entry("спаисбо", "спасибо"),
            Map.entry("спсаибо", "спасибо"),
            Map.entry("спосибо", "спасибо"),
            Map.entry("спассибо", "спасибо"),

            Map.entry("котоырй", "который"),
            Map.entry("коотрый", "который"),
            Map.entry("каторый", "который")
    );

    private AutoCorrector() {}

    public static String correct(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }

        String result = word;

        if (DOUBLE_CAPS_CYRILLIC.matcher(result).matches()) {
            result = result.charAt(0) + result.substring(1).toLowerCase(RU_LOCALE);
        }

        String byDict = TYPOS.get(result.toLowerCase(RU_LOCALE));
        if (byDict != null) {
            result = applyCase(result, byDict);
        }

        result = replaceVowel(result, JI_SHI, 'и');
        result = replaceVowel(result, CHA_SHA, 'а');
        result = replaceVowel(result, CHU_SHU, 'у');

        return result;
    }

    private static String replaceVowel(String text, Pattern pattern, char lowerVowel) {
        Matcher matcher = pattern.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String consonant = matcher.group(1);
            char originalVowel = matcher.group(2).charAt(0);
            char replacement = Character.isUpperCase(originalVowel)
                    ? Character.toUpperCase(lowerVowel)
                    : lowerVowel;
            matcher.appendReplacement(sb, Matcher.quoteReplacement(consonant + replacement));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private static String applyCase(String template, String target) {
        if (isAllUpperCase(template)) {
            return target.toUpperCase(RU_LOCALE);
        }
        if (isCapitalized(template)) {
            return Character.toUpperCase(target.charAt(0)) + target.substring(1);
        }
        return target;
    }

    private static boolean isAllUpperCase(String word) {
        boolean hasLetter = false;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (Character.isLetter(ch)) {
                hasLetter = true;
                if (!Character.isUpperCase(ch)) {
                    return false;
                }
            }
        }
        return hasLetter;
    }

    private static boolean isCapitalized(String word) {
        if (!Character.isUpperCase(word.charAt(0))) {
            return false;
        }
        for (int i = 1; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (Character.isLetter(ch) && !Character.isLowerCase(ch)) {
                return false;
            }
        }
        return true;
    }
}