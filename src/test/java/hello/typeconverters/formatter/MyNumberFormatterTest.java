package hello.typeconverters.formatter;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class MyNumberFormatterTest {

    MyNumberFormatter formatter = new MyNumberFormatter();

    // 문자열 -> 숫자
    @Test
    void parse() throws ParseException {
        Number result = formatter.parse("1,000", Locale.KOREA);
        assertThat(result).isEqualTo(1000L);
    }

    // 숫자 -> 문자열
    @Test
    void print() {
        String result = this.formatter.print(1000, Locale.KOREA);
        assertThat(result).isEqualTo("1,000");
    }
}