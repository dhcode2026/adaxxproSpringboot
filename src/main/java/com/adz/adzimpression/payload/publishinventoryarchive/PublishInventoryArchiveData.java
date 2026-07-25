package com.adz.adzimpression.payload.publishinventoryarchive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PublishInventoryArchiveData implements Serializable {

    private List<InformationPublishInventoryArchive> informationPublishInventoryArchives;
    private Integer page;
    private Integer size;
    private Long totalRows;
    private Long totalPages;
}
