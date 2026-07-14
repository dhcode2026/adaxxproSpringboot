package com.adz.adzimpression.payload.version;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VersionData implements Serializable {

    private List<InformationVersion> informationVersions;
}
