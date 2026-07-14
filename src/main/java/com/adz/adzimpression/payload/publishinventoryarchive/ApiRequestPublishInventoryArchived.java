package com.adz.adzimpression.payload.publishinventoryarchive;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ApiRequestPublishInventoryArchived {

  private List<String> domainType;
  private List<String> adType;
  private List<String> deviceType;
  private List<String> adSize;
  private List<String> categories;
  private List<String> exchange;
  private Boolean filterType;
  private List<String> country;
  private List<String> region;
}
