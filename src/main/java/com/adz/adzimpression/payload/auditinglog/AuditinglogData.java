package com.adz.adzimpression.payload.auditinglog;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AuditinglogData implements Serializable {
    private List<InformationAuditing> auditingList;

    
}
