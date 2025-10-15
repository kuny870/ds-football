//package net.ds.football.repository;
//
//import net.ds.football.common.enums.UserDvType;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.Optional;
//
//public interface UserRepository extends JpaRepository<User, Long> {
//
//    Optional<User> findByUserIdAndUserDvTyAndDelAt(String userId, UserDvType userDvType, String delAt);
//
//    Optional<User> findByUserIdAndUserDvTyAndUseAtAndDelAt(String userId, UserDvType userDvType, String useAt, String delAt);
//
//    Optional<User> findByIdAndUserDvTyAndUseAtAndDelAt(Long userId, UserDvType userDvType, String useAt, String delAt);
//
//}
