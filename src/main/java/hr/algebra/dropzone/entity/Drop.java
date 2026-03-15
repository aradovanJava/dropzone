package hr.algebra.dropzone.entity;

import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "drops")
public class Drop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String name;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String brand;

    @Size(max = 100)
    private String colorway;

    @Size(max = 100)
    private String sku;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DropCategory category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DropStatus status;

    @DecimalMin("0.00")
    @Column(precision = 10, scale = 2)
    private BigDecimal retailPrice;

    @DecimalMin("0.00")
    @Column(precision = 10, scale = 2)
    private BigDecimal resellPrice;

    private LocalDate dropDate;

    @Size(max = 500)
    @Column(length = 500)
    private String retailerUrl;

    @Size(max = 2000)
    @Column(length = 2000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by_id")
    private User addedBy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }
    public String getName()                      { return name; }
    public void setName(String name)             { this.name = name; }
    public String getBrand()                     { return brand; }
    public void setBrand(String brand)           { this.brand = brand; }
    public String getColorway()                  { return colorway; }
    public void setColorway(String colorway)     { this.colorway = colorway; }
    public String getSku()                       { return sku; }
    public void setSku(String sku)               { this.sku = sku; }
    public DropCategory getCategory()            { return category; }
    public void setCategory(DropCategory c)      { this.category = c; }
    public DropStatus getStatus()                { return status; }
    public void setStatus(DropStatus s)          { this.status = s; }
    public BigDecimal getRetailPrice()           { return retailPrice; }
    public void setRetailPrice(BigDecimal p)     { this.retailPrice = p; }
    public BigDecimal getResellPrice()           { return resellPrice; }
    public void setResellPrice(BigDecimal p)     { this.resellPrice = p; }
    public LocalDate getDropDate()               { return dropDate; }
    public void setDropDate(LocalDate dropDate)  { this.dropDate = dropDate; }
    public String getRetailerUrl()               { return retailerUrl; }
    public void setRetailerUrl(String url)       { this.retailerUrl = url; }
    public String getNotes()                     { return notes; }
    public void setNotes(String notes)           { this.notes = notes; }
    public User getAddedBy()                     { return addedBy; }
    public void setAddedBy(User addedBy)         { this.addedBy = addedBy; }
    public LocalDateTime getCreatedAt()          { return createdAt; }
    public void setCreatedAt(LocalDateTime t)    { this.createdAt = t; }
    public LocalDateTime getUpdatedAt()          { return updatedAt; }
    public void setUpdatedAt(LocalDateTime t)    { this.updatedAt = t; }
}
