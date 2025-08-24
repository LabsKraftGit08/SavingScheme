package com.example.SavingScheme.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.SavingScheme.Model.Favourite;
import java.util.List;
import java.util.Optional;
@Repository
public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    List<Favourite> findByCustomerId(Long customerId);
    Optional<Favourite> findById(Long favId);
    //save favourite
    @SuppressWarnings("unchecked")
    Favourite save(Favourite favourite);
        
}
