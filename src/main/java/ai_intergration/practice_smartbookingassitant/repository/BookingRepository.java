package ai_intergration.practice_smartbookingassitant.repository;


import ai_intergration.practice_smartbookingassitant.model.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

}
