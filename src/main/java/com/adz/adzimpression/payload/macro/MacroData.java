package com.adz.adzimpression.payload.macro;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
@Data
@AllArgsConstructor
public class MacroData {
    private List<InformationMacro> InformationMacros;
}
