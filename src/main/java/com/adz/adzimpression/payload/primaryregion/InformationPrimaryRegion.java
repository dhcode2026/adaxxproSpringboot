package com.adz.adzimpression.payload.primaryregion;

import com.adz.adzimpression.model.City;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationPrimaryRegion implements Serializable {

    private Long Id;
    private String name;
    private String iso2;
    private Float latitude;
    private Float longitude;
    private String iso3166_2;



}
