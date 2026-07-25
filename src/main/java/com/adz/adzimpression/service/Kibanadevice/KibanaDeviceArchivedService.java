package com.adz.adzimpression.service.Kibanadevice;

import com.adz.adzimpression.payload.Kibanadevicearchived.ApiRequestKibanaDeviceArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.ApiResponseKibanadeviceArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiResponseKibanaCountryArchived;

public interface KibanaDeviceArchivedService {


    ApiResponseKibanadeviceArchived getAllKibanaDevice(
            ApiRequestKibanaDeviceArchived apiRequestKibanaDeviceArchived,
            Integer page,
            Integer size);
}
