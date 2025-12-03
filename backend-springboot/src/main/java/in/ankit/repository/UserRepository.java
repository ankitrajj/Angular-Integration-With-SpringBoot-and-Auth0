package in.ankit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import in.ankit.model.User;

public interface UserRepository extends JpaRepository<User, String> {
}
