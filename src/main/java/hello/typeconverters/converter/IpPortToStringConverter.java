package hello.typeconverters.converter;

import hello.typeconverters.type.IpPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;

@Slf4j
public class IpPortToStringConverter implements Converter<IpPort,String> {

    @Override
    public String convert(IpPort source) {
        log.info("convert source={}",source);
        return source.getIp() + ":" + source.getPort();
    }
}
