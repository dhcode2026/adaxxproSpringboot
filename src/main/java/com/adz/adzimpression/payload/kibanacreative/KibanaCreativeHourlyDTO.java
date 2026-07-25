package com.adz.adzimpression.payload.kibanacreative;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class KibanaCreativeHourlyDTO  implements Serializable {

    private Long creativeId;
    private Long totalRequest;
    private Long totalResponse;
    private Long totalWin;
    private String name;
    private String type;
    private String impressionTrackingUrl;
    private Integer width;
    private Integer height;
    private String destinationUrl;
    private Integer vastVideoDuration;
    private Integer startCount;
    private Integer percent25;
    private Integer percent50;
    private Integer percent75;
    private Integer completeCount;
    private Integer resumeCount;
    private Integer muteCount;
    private Integer unmuteCount;
    private Integer pauseCount;
    private Integer fullscreenCount;
    private String hourlyReport;
    private Integer click;

}
