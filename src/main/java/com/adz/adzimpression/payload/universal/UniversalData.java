package com.adz.adzimpression.payload.universal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UniversalData implements Serializable {

    List<InformationUniversal> informationUniversals;

}
