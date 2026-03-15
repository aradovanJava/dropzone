package hr.algebra.dropzone.controller.rest;

import hr.algebra.dropzone.dto.DropDto;
import hr.algebra.dropzone.entity.User;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import hr.algebra.dropzone.service.DropService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/drops")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Drops", description = "Sneaker and streetwear drop CRUD and search")
public class DropRestController {

    private final DropService dropService;

    public DropRestController(DropService dropService) {
        this.dropService = dropService;
    }

    @GetMapping
    @Operation(summary = "Get all drops")
    public ResponseEntity<List<DropDto>> getAll() {
        return ResponseEntity.ok(dropService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a single drop by ID")
    public ResponseEntity<DropDto> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(dropService.findById(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Search drops by name, brand, category or status")
    public ResponseEntity<List<DropDto>> search(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) DropCategory category,
        @RequestParam(required = false) DropStatus status,
        @RequestParam(required = false) String brand
    ) {
        return ResponseEntity.ok(dropService.search(query, category, status, brand));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new drop entry (admin only)")
    public ResponseEntity<DropDto> create(
        @Valid @RequestBody DropDto dto,
        @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dropService.create(dto, currentUser));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a drop entry (admin only)")
    public ResponseEntity<DropDto> update(
        @PathVariable Long id,
        @Valid @RequestBody DropDto dto
    ) {
        try {
            return ResponseEntity.ok(dropService.update(id, dto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a drop entry (admin only)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            dropService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
