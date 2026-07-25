package com.adz.adzimpression.service.publishinventoryarchive;

import com.adz.adzimpression.payload.publishinventoryarchive.ApiRequestPublishInventoryArchived;
import com.adz.adzimpression.payload.publishinventoryarchive.ApiResponsePublishInventoryArchive;

public interface PublishInventoryArchiveService {

    ApiResponsePublishInventoryArchive getAllPublishInventoryArchive(
            ApiRequestPublishInventoryArchived apiRequestPublishInventoryArchived,
            Integer page,
            Integer size);

}
