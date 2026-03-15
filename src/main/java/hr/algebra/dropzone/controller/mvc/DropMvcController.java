package hr.algebra.dropzone.controller.mvc;

import hr.algebra.dropzone.dto.DropDto;
import hr.algebra.dropzone.entity.User;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import hr.algebra.dropzone.service.DropService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

@Controller
@RequestMapping("/drops")
public class DropMvcController {

    private final DropService dropService;

    public DropMvcController(DropService dropService) {
        this.dropService = dropService;
    }

    @GetMapping
    public String list(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) DropCategory category,
        @RequestParam(required = false) DropStatus status,
        @RequestParam(required = false) String brand,
        Model model
    ) {
        boolean searching = query != null || category != null || status != null || brand != null;
        model.addAttribute("drops", searching
            ? dropService.search(query, category, status, brand)
            : dropService.findAll());
        model.addAttribute("categories", DropCategory.values());
        model.addAttribute("statuses", DropStatus.values());
        model.addAttribute("query", query);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("brand", brand);
        return "drops/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("drop", dropService.findById(id));
            return "drops/detail";
        } catch (NoSuchElementException e) {
            return "redirect:/drops";
        }
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String newForm(Model model) {
        model.addAttribute("drop", new DropDto(
            null, "", "", "", "", null, null,
            BigDecimal.ZERO, BigDecimal.ZERO, null, "", "", null, null, null
        ));
        model.addAttribute("categories", DropCategory.values());
        model.addAttribute("statuses", DropStatus.values());
        model.addAttribute("editMode", false);
        return "drops/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(
        @Valid @ModelAttribute("drop") DropDto dto,
        BindingResult result,
        @AuthenticationPrincipal User currentUser,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("categories", DropCategory.values());
            model.addAttribute("statuses", DropStatus.values());
            model.addAttribute("editMode", false);
            return "drops/form";
        }
        dropService.create(dto, currentUser);
        redirectAttributes.addFlashAttribute("successMessage", "Drop added to your tracker.");
        return "redirect:/drops";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("drop", dropService.findById(id));
            model.addAttribute("categories", DropCategory.values());
            model.addAttribute("statuses", DropStatus.values());
            model.addAttribute("editMode", true);
            return "drops/form";
        } catch (NoSuchElementException e) {
            return "redirect:/drops";
        }
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String update(
        @PathVariable Long id,
        @Valid @ModelAttribute("drop") DropDto dto,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("categories", DropCategory.values());
            model.addAttribute("statuses", DropStatus.values());
            model.addAttribute("editMode", true);
            return "drops/form";
        }
        dropService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Drop updated.");
        return "redirect:/drops";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        dropService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Drop removed.");
        return "redirect:/drops";
    }
}
