package hr.algebra.dropzone.config;

import hr.algebra.dropzone.entity.Drop;
import hr.algebra.dropzone.entity.User;
import hr.algebra.dropzone.enums.DropCategory;
import hr.algebra.dropzone.enums.DropStatus;
import hr.algebra.dropzone.enums.Role;
import hr.algebra.dropzone.repository.DropRepository;
import hr.algebra.dropzone.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final DropRepository dropRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
        UserRepository userRepository,
        DropRepository dropRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.dropRepository = dropRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.count() > 0) return;

        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@dropzone.hr");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);
        admin = userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setEmail("user@dropzone.hr");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRole(Role.USER);
        userRepository.save(user);

        createDrop("Air Jordan 1 Retro High OG", "Nike", "University Blue", "555088-134",
            DropCategory.SNEAKERS, DropStatus.COPPED,
            new BigDecimal("180.00"), new BigDecimal("620.00"),
            LocalDate.of(2021, 3, 6),
            "https://www.nike.com",
            "One of the cleanest colourways ever. Grabbed a pair on SNKRS.", admin);

        createDrop("Yeezy Boost 350 V2 Zebra", "Adidas", "White/Core Black/Red", "CP9654",
            DropCategory.SNEAKERS, DropStatus.WATCHLIST,
            new BigDecimal("220.00"), new BigDecimal("380.00"),
            LocalDate.of(2025, 6, 21),
            "https://www.adidas.com",
            "Restocking again. Setting a reminder.", admin);

        createDrop("Supreme Box Logo Hoodie FW25", "Supreme", "Navy", null,
            DropCategory.APPAREL, DropStatus.UPCOMING,
            new BigDecimal("168.00"), new BigDecimal("850.00"),
            LocalDate.of(2025, 9, 4),
            "https://www.supremenewyork.com",
            "Thursday drop. Need to be online at 11am sharp.", admin);

        createDrop("New Balance 9060 Sea Salt", "New Balance", "Sea Salt/White", "U9060AAB",
            DropCategory.SNEAKERS, DropStatus.COPPED,
            new BigDecimal("150.00"), new BigDecimal("210.00"),
            LocalDate.of(2023, 11, 10),
            "https://www.newbalance.com",
            "Underrated pick. Super comfortable for daily wear.", admin);

        createDrop("Palace x Oakley Collab Jacket", "Palace", "Black", null,
            DropCategory.COLLAB, DropStatus.MISSED,
            new BigDecimal("320.00"), new BigDecimal("900.00"),
            LocalDate.of(2024, 12, 14),
            "https://www.palaceskateboards.com",
            "Slept on this one. Gone in 3 minutes.", admin);

        createDrop("Corteiz Alcatraz Jacket", "Corteiz", "Forest Green", null,
            DropCategory.APPAREL, DropStatus.SOLD_OUT,
            new BigDecimal("200.00"), new BigDecimal("550.00"),
            LocalDate.of(2024, 10, 5),
            "https://www.crtz.xyz",
            "Corteiz always sells out immediately. Need faster checkout.", admin);

        createDrop("Asics Gel-Kayano 14 Cream", "Asics", "Cream/White", "1201A019-109",
            DropCategory.SNEAKERS, DropStatus.AVAILABLE,
            new BigDecimal("130.00"), new BigDecimal("175.00"),
            LocalDate.of(2025, 2, 20),
            "https://www.asics.com",
            "Retro running silhouette having a moment right now.", admin);

        createDrop("Travis Scott x Nike SB Dunk Low", "Nike", "Sail/Wheat", "DO9406-200",
            DropCategory.COLLAB, DropStatus.WATCHLIST,
            new BigDecimal("110.00"), new BigDecimal("2200.00"),
            LocalDate.of(2025, 8, 1),
            "https://www.nike.com",
            "If the leak is real this will be one of the biggest drops of the year.", admin);
    }

    private void createDrop(String name, String brand, String colorway, String sku,
                             DropCategory category, DropStatus status,
                             BigDecimal retail, BigDecimal resell,
                             LocalDate dropDate, String url, String notes, User addedBy) {
        Drop drop = new Drop();
        drop.setName(name);
        drop.setBrand(brand);
        drop.setColorway(colorway);
        drop.setSku(sku);
        drop.setCategory(category);
        drop.setStatus(status);
        drop.setRetailPrice(retail);
        drop.setResellPrice(resell);
        drop.setDropDate(dropDate);
        drop.setRetailerUrl(url);
        drop.setNotes(notes);
        drop.setAddedBy(addedBy);
        dropRepository.save(drop);
    }
}
