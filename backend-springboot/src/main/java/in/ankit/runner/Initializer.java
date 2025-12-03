package in.ankit.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.ankit.model.Event;
import in.ankit.model.Group;
import in.ankit.repository.GroupRepository;

import java.time.Instant;
import java.util.Collections;
import java.util.stream.Stream;

@Component
public class Initializer implements CommandLineRunner {

    private final GroupRepository repository;

    public Initializer(GroupRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... strings) {
        Stream.of("Buxar Gym", "Patna Gym", "Delhi Gym", "Gaya Gym", "Aara Gym")
            .forEach(name -> repository.save(new Group(name)));

        Group gym = repository.findByName("Buxar Gym");
        Event e = new Event(Instant.parse("2024-04-24T18:00:00.000Z"),
            "What the Heck?",
            "Learn how and where OAuth can benefit your applications.");
        gym.setEvents(Collections.singleton(e));
        repository.save(gym);

        repository.findAll().forEach(System.out::println);
    }
}
