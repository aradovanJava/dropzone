package hr.algebra.dropzone.repository;

import hr.algebra.dropzone.entity.Drop;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DropRepository extends JpaRepository<Drop, Long> {

    @Query("""
        SELECT d FROM Drop d
        WHERE (:query IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :query, '%'))
                              OR LOWER(d.brand) LIKE LOWER(CONCAT('%', :query, '%')))
          AND (:category IS NULL OR d.category = :category)
          AND (:status IS NULL OR d.status = :status)
          AND (:brand IS NULL OR LOWER(d.brand) LIKE LOWER(CONCAT('%', :brand, '%')))
        ORDER BY d.dropDate DESC, d.createdAt DESC
        """)
    List<Drop> search(
        @Param("query") String query,
        @Param("category") DropCategory category,
        @Param("status") DropStatus status,
        @Param("brand") String brand
    );

    List<Drop> findAllByOrderByCreatedAtDesc();
}
