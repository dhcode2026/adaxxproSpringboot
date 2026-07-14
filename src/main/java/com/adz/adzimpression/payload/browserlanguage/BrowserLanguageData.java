package com.adz.adzimpression.payload.browserlanguage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrowserLanguageData implements Serializable {

    private List<InformationBrowserLanguage>  informationBrowserLanguageList;
}
