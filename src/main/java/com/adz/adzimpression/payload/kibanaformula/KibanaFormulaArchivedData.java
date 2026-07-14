package com.adz.adzimpression.payload.kibanaformula;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaFormulaArchivedData implements Serializable {

    private List<InformationKibanaFormulaArchived> informationKibanaFormulaArchiveds;
}
