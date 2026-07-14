package com.adz.adzimpression.payload.menu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MenuData implements Serializable {

    private List<InformationMenu> informationMenu;
}
