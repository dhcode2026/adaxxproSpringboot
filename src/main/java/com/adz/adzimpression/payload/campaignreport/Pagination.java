package com.adz.adzimpression.payload.campaignreport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagination implements Serializable {

    private long totalElements;
    private int totalPages;
    private int pageNumber;
    private int pageSize;
}
