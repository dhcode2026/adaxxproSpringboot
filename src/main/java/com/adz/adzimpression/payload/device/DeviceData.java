package com.adz.adzimpression.payload.device;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceData implements Serializable {

    private List<InformationDevice> informationDevice;
}
