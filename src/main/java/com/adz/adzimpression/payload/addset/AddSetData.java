package com.adz.adzimpression.payload.addset;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddSetData implements Serializable {

    private List<InformationAddSet>  informationAddSetList;
}
