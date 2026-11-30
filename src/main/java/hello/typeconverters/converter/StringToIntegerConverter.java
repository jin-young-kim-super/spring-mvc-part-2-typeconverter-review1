package hello.typeconverters.converter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;

/**
 * 문자열 -> 숫자 변환 Converter
 */

@Slf4j
public class StringToIntegerConverter implements Converter<String,Integer> {

    @Override
    public Integer convert(String source) {

        log.info("convert source={}",source);
        return Integer.valueOf(source);

    }
}
