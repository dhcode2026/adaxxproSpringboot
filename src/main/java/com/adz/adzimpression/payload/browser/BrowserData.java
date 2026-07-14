package com.adz.adzimpression.payload.browser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrowserData implements Serializable {

    private List<InformationBrowser> informationBrowsers;
}
