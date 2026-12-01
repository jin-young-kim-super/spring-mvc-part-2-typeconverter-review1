package hello.typeconverters.formatter;


import lombok.extern.slf4j.Slf4j;
import org.springframework.format.Formatter;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

@Slf4j
public class MyNumberFormatter implements Formatter<Number> {

    // 문자열 -> Integer 객체
    @Override
    public Number parse(String text, Locale locale) throws ParseException {
        log.info("text={}, locale={}", text,locale);
        NumberFormat formatter = NumberFormat.getInstance(locale);
        return formatter.parse(text);
    }

    // Integer 객체 -> 문자열
    @Override
    public String print(Number object, Locale locale) {
        log.info("object={}, locale={}",object,locale);
        NumberFormat formatter = NumberFormat.getInstance(locale);
        String result = formatter.format(object);
        return result;
    }
}
