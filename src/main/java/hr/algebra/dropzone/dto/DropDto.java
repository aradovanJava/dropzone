package hr.algebra.dropzone.dto;

import hr.algebra.dropzone.entity.Drop;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Sneaker / streetwear drop data transfer object")
public record DropDto(

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    Long id,

    @NotBlank @Size(max = 200)
    @Schema(description = "Drop name", example = "Air Jordan 1 Retro High OG")
    String name,

    @NotBlank @Size(max = 100)
    @Schema(description = "Brand", example = "Nike")
    String brand,

    @Size(max = 100)
    @Schema(description = "Colorway", example = "University Blue")
    String colorway,

    @Size(max = 100)
    @Schema(description = "SKU / style code", example = "555088-134")
    String sku,

    @NotNull
    @Schema(description = "Category")
    DropCategory category,

    @NotNull
    @Schema(description = "Status")
    DropStatus status,

    @DecimalMin("0.00")
    @Schema(description = "Retail price in EUR", example = "180.00")
    BigDecimal retailPrice,

    @DecimalMin("0.00")
    @Schema(description = "Estimated resell price in EUR", example = "450.00")
    BigDecimal resellPrice,

    @Schema(description = "Official drop date", example = "2025-09-15")
    LocalDate dropDate,

    @Size(max = 500)
    @Schema(description = "Retailer URL")
    String retailerUrl,

    @Size(max = 2000)
    @Schema(description = "Personal notes")
    String notes,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    String addedBy,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime createdAt,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime updatedAt
) {
    public static DropDto from(Drop drop) {
        return new DropDto(
            drop.getId(),
            drop.getName(),
            drop.getBrand(),
            drop.getColorway(),
            drop.getSku(),
            drop.getCategory(),
            drop.getStatus(),
            drop.getRetailPrice(),
            drop.getResellPrice(),
            drop.getDropDate(),
            drop.getRetailerUrl(),
            drop.getNotes(),
            drop.getAddedBy() != null ? drop.getAddedBy().getUsername() : null,
            drop.getCreatedAt(),
            drop.getUpdatedAt()
        );
    }

    public void applyTo(Drop drop) {
        drop.setName(name);
        drop.setBrand(brand);
        drop.setColorway(colorway);
        drop.setSku(sku);
        drop.setCategory(category);
        drop.setStatus(status);
        drop.setRetailPrice(retailPrice);
        drop.setResellPrice(resellPrice);
        drop.setDropDate(dropDate);
        drop.setRetailerUrl(retailerUrl);
        drop.setNotes(notes);
    }
}
