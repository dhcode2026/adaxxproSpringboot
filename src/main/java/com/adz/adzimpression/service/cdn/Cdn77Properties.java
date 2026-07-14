package com.adz.adzimpression.service.cdn;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "media.storage.cdn77")
@Getter
@Setter
public class Cdn77Properties {
    private String bucket;
    private String endpointUrl;
    private String publicUrl;
    private String region;
    private String accessKey;
    private String secretKey;
}