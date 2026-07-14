package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.Where;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "brands")
public class Brand  implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long brandId;

    private String brandName;
    private String brandDomain;
    private String notes;

    private List<Integer> brandCategory;
    private Integer status=1;

    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date updatedAt;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> 3")
    private Set<Groups> groups;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> 3")
    private Set<CRMAudience>  crmAudience;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> 3")
    private Set<Audience> audiences;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> 3")
    private Set<UniversalPixels> universalPixels;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> '3'")
    private Set<BannerImage> bannerImages;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> '3'")
    private Set<BannerAudio> bannerAudios;

    @OneToMany(mappedBy = "brandId",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> '3'")
    private Set<BannerNative> bannerNatives;

    @OneToMany(mappedBy = "brand",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> '3'")
    private Set<BannerVideos> bannerVideos;

    @OneToMany(mappedBy = "brands",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonManagedReference
    @Where(clause = "status <> '3'")
    private Set<Creatives> creatives;
}
