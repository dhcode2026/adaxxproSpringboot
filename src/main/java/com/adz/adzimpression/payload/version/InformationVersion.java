package com.adz.adzimpression.payload.version;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationVersion implements Serializable {

    private Long versionId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
