package com.adz.adzimpression.payload.addons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddonsData implements Serializable {

    private List<InformationAddons> addonsList;
}
