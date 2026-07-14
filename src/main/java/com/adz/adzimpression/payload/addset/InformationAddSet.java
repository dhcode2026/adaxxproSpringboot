package com.adz.adzimpression.payload.addset;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationAddSet  implements Serializable {

    private Long addSetId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
