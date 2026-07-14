package com.adz.adzimpression.payload.universalpixels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniversalPixelsData implements Serializable {

    private List<InformationUniversalPixels> informationUniversalPixels;
}
