package com.adz.adzimpression.payload.creatives;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreativesData implements Serializable {

    private List<InformationCreatives> informationCreatives;
}
