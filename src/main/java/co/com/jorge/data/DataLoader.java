package co.com.jorge.data;

import co.com.jorge.domain.Category;
import co.com.jorge.domain.Role;
import co.com.jorge.domain.User;
import co.com.jorge.repository.CategoryRepository;
import co.com.jorge.repository.RoleRepository;
import co.com.jorge.repository.SpeakerRepository;
import co.com.jorge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;


@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final CategoryRepository categoryRepository;
    private final SpeakerRepository speakerRepository;

    @Override
    @NullMarked
    @Transactional
    public void run(String... args) throws Exception {
        var adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .name("ADMIN")
                        .build())
                );
        var userRole = roleRepository.findByName("USER")
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .name("USER")
                        .build())
                );

        if(userRepository.findByUsername("admin").isEmpty()) {
            var adminUser = User.builder()
                    .name("Administrator")
                    .username("admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("admin"))
                    .roles(Set.of(adminRole, userRole))
                    .build();
            userRepository.save(adminUser);
            System.out.println("Admin user created with username: " + adminUser.getUsername());
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            var normalUser = User.builder()
                    .name("Normal User")
                    .username("user")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("user"))
                    .roles(Set.of(userRole))
                    .build();
            userRepository.save(normalUser);
            System.out.println("Normal user created with username: " + normalUser.getUsername());
        }

        // Create and save categories

        if (categoryRepository.findByName("Conference").isEmpty()) {
            var defaultCategory = Category.builder()
                    .name("Conference")
                    .description("Conferences are large gatherings of people who come together to discuss and learn about a specific topic or industry. They often feature keynote speakers, panel discussions, and networking opportunities.")
                    .build();
            categoryRepository.save(defaultCategory);
            System.out.println("Default category created with name: " + defaultCategory.getName());
        }

        if (categoryRepository.findByName("Workshop").isEmpty()) {
            var defaultCategory = Category.builder()
                    .name("Workshop")
                    .description("Workshops are interactive sessions where participants can learn and practice new skills. They are typically led by experts in the field and provide hands-on experience.")
                    .build();
            categoryRepository.save(defaultCategory);
            System.out.println("Default category created with name: " + defaultCategory.getName());
        }

        if (categoryRepository.findByName("Webinar").isEmpty()) {
            var defaultCategory = Category.builder()
                    .name("Webinar")
                    .description("Webinars are online seminars that allow participants to join remotely. They are often used for educational purposes, product demonstrations, and industry updates.")
                    .build();
            categoryRepository.save(defaultCategory);
            System.out.println("Default category created with name: " + defaultCategory.getName());
        }

        // Create and save a default speaker
        if (speakerRepository.findByEmail("johndoe@example.com").isEmpty()) {
            var defaultSpeaker = co.com.jorge.domain.Speaker.builder()
                    .name("John Doe")
                    .email("johndoe@example.com")
                    .bio("John Doe is a seasoned speaker with expertise in technology and innovation. He has spoken at numerous conferences and workshops, sharing his insights on the latest trends in the industry.")
                    .build();
            speakerRepository.save(defaultSpeaker);
            System.out.println("Default speaker created with name: " + defaultSpeaker.getName());
        }

        if (speakerRepository.findByEmail("janedoe@example.com").isEmpty()) {
            var anotherSpeaker = co.com.jorge.domain.Speaker.builder()
                    .name("Jane Doe")
                    .email("janedoe@example.com")
                    .bio("Jane Doe is an experienced speaker with a focus on leadership and personal development. She has delivered talks at various events, inspiring audiences with her insights and practical advice.")
                    .build();
            speakerRepository.save(anotherSpeaker);
            System.out.println("Another speaker created with name: " + anotherSpeaker.getName());
        }
    }
}
