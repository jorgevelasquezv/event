package co.com.jorge.data;

import co.com.jorge.domain.Category;
import co.com.jorge.domain.Event;
import co.com.jorge.domain.Role;
import co.com.jorge.domain.Speaker;
import co.com.jorge.domain.User;
import co.com.jorge.repository.CategoryRepository;
import co.com.jorge.repository.EventRepository;
import co.com.jorge.repository.RoleRepository;
import co.com.jorge.repository.SpeakerRepository;
import co.com.jorge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final CategoryRepository categoryRepository;
    private final SpeakerRepository speakerRepository;
    private final EventRepository eventRepository;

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
        Category conference = null;
        if (categoryRepository.findByName("Conference").isEmpty()) {
            conference = Category.builder()
                    .name("Conference")
                    .description("Conferences are large gatherings of people who come together to discuss and learn about a specific topic or industry. They often feature keynote speakers, panel discussions, and networking opportunities.")
                    .build();
            categoryRepository.save(conference);
            System.out.println("Default category created with name: " + conference.getName());
        }

        Category workshop = null;
        if (categoryRepository.findByName("Workshop").isEmpty()) {
            workshop = Category.builder()
                    .name("Workshop")
                    .description("Workshops are interactive sessions where participants can learn and practice new skills. They are typically led by experts in the field and provide hands-on experience.")
                    .build();
            categoryRepository.save(workshop);
            System.out.println("Default category created with name: " + workshop.getName());
        }

        Category webinar = null;
        if (categoryRepository.findByName("Webinar").isEmpty()) {
            webinar = Category.builder()
                    .name("Webinar")
                    .description("Webinars are online seminars that allow participants to join remotely. They are often used for educational purposes, product demonstrations, and industry updates.")
                    .build();
            categoryRepository.save(webinar);
            System.out.println("Default category created with name: " + webinar.getName());
        }

        // Create and save a default speaker
        Speaker john = null;
        if (speakerRepository.findByEmail("johndoe@example.com").isEmpty()) {
            john = Speaker.builder()
                    .name("John Doe")
                    .email("johndoe@example.com")
                    .bio("John Doe is a seasoned speaker with expertise in technology and innovation. He has spoken at numerous conferences and workshops, sharing his insights on the latest trends in the industry.")
                    .build();
            speakerRepository.save(john);
            System.out.println("Default speaker created with name: " + john.getName());
        }

        Speaker jane = null;
        if (speakerRepository.findByEmail("janedoe@example.com").isEmpty()) {
            jane = Speaker.builder()
                    .name("Jane Doe")
                    .email("janedoe@example.com")
                    .bio("Jane Doe is an experienced speaker with a focus on leadership and personal development. She has delivered talks at various events, inspiring audiences with her insights and practical advice.")
                    .build();
            speakerRepository.save(jane);
            System.out.println("Another speaker created with name: " + jane.getName());
        }

        // --- NUEVA LÓGICA PARA CREAR Y GUARDAR EVENTOS ---
        if (eventRepository.count() == 0) { // Solo cargar eventos si la tabla está vacía
            List<Event> events = new ArrayList<>();
            LocalDate baseDate = LocalDate.now();

            for (int i = 1; i <= 60; i++) { // Cambia 60 al número deseado de eventos
                Event event = Event.builder()
                        .name("Evento " + (i < 10 ? "0" + i : i) + ": Conferencia de Tecnología " + (i % 5 + 1))
                        .date(baseDate.plusDays(i)) // Fechas futuras
                        .location("Sala " + (i % 10 + 1)) // 10 localizaciones diferentes
                        .build();

                // Asignar una categoría
                if (i % 3 == 0) {
                    event.updateCategory(conference);
                } else if (i % 3 == 1) {
                    event.updateCategory(workshop);
                } else {
                    event.updateCategory(webinar);
                }

                // Asignar al menos un orador
                if (i % 2 == 0) {
                    event.addSpeaker(john); // Usamos el método addSpeaker para manejar la relación
                } else {
                    event.addSpeaker(jane);
                }
                // Si quieres que algunos tengan ambos oradores:
                if (i % 5 == 0) {
                    event.addSpeaker(john);
                    event.addSpeaker(jane);
                }


                events.add(event);
            }

            eventRepository.saveAll(events);
            System.out.println("Cargados " + events.size() + " eventos de prueba en la base de datos.");
        }
    }
}
