package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo {

    public static void basicRegex() {
        String input = "i am family man";
        Pattern pattern = Pattern.compile("Man", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(input);
        IO.print("Match found -" + matcher.find());
    }

    /**
     * Find one character from the options between the brackets
     */
    public static void regexSquareBracket() {
        String i1 = "Women", i2 = "men", i3 = "Spider men", i4 = "Spider man";
        //man or man
        Pattern pattern = Pattern.compile("m[ea]n", Pattern.CASE_INSENSITIVE);
        IO.println(pattern.matcher(i1).find());
        IO.println(pattern.matcher(i2).find());
        IO.println(pattern.matcher(i3).find());
        IO.println(pattern.matcher(i4).find());
    }
}
