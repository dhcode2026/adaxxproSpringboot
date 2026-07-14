package com.adz.adzimpression.service.impressionctr;

import com.adz.adzimpression.payload.impressionctr.ImpCtrRequestDashboard;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrResponse;

import java.util.List;

public interface ImpressionCtrService {
    List<ImpressionCtrResponse> impressionctr(ImpCtrRequestDashboard request);
}
