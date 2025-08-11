import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TuoFeng {

    private static Pattern linePattern = Pattern.compile("_(\\w)");

    /** 下划线转驼峰 */
    public static String lineToHump(String str) {
        str = str.toLowerCase();
        Matcher matcher = linePattern.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, matcher.group(1).toUpperCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    public static void main(String[] args) {
        String column = "order_create_time_row";
        String tuoFengName = lineToHump(column);
        String conditionStart = "<if test = \"" + tuoFengName + " != null and "+ tuoFengName +" !='' \">";
        String conditionContent = column + "=#{" + tuoFengName +"}";
        String conditionEnd = "</if>";
        String condition = conditionStart+ conditionContent + conditionEnd;
        System.out.println(condition);
    }
}
