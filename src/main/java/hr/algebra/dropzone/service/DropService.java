package hr.algebra.dropzone.service;

import hr.algebra.dropzone.dto.DropDto;
import hr.algebra.dropzone.entity.Drop;
import hr.algebra.dropzone.entity.User;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import hr.algebra.dropzone.repository.DropRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class DropService {

    private final DropRepository dropRepository;

    public DropService(DropRepository dropRepository) {
        this.dropRepository = dropRepository;
    }

    public List<DropDto> findAll() {
        return dropRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(DropDto::from)
            .toList();
    }

    public DropDto findById(Long id) {
        return dropRepository.findById(id)
            .map(DropDto::from)
            .orElseThrow(() -> new NoSuchElementException("Drop not found: " + id));
    }

    public List<DropDto> search(String query, DropCategory category, DropStatus status, String brand) {
        String nq = (query != null && query.isBlank()) ? null : query;
        String nb = (brand != null && brand.isBlank()) ? null : brand;
        return dropRepository.search(nq, category, status, nb)
            .stream()
            .map(DropDto::from)
            .toList();
    }

    @Transactional
    public DropDto create(DropDto dto, User creator) {
        Drop drop = new Drop();
        dto.applyTo(drop);
        drop.setAddedBy(creator);
        return DropDto.from(dropRepository.save(drop));
    }

    @Transactional
    public DropDto update(Long id, DropDto dto) {
        Drop drop = dropRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Drop not found: " + id));
        dto.applyTo(drop);
        return DropDto.from(dropRepository.save(drop));
    }

    @Transactional
    public void delete(Long id) {
        if (!dropRepository.existsById(id)) {
            throw new NoSuchElementException("Drop not found: " + id);
        }
        dropRepository.deleteById(id);
    }
}
