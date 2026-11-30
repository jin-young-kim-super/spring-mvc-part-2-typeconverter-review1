package hello.typeconverters.type;

import lombok.EqualsAndHashCode;
import lombok.Getter;


/**
 * 스프링 타입 컨버터가 지원하지 않는 사용자 정의 형타입
 */

@Getter
@EqualsAndHashCode
public class IpPort {

    private String ip;
    private int port;

    public IpPort(String ip, int port) {
        this.ip = ip;
        this.port = port;
    }
}
