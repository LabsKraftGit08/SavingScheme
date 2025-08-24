package com.example.SavingScheme.Service;
// Generate the Fav service for  Stores and view savings scheme details from Favourite model
import org.springframework.stereotype.Service;
import com.example.SavingScheme.Model.Favourite;
import com.example.SavingScheme.Repository.FavouriteRepository;
import java.util.List;
import java.util.Optional;
@Service
public class FabouriteService {
    private final FavouriteRepository favouriteRepository;

    public FabouriteService(FavouriteRepository favouriteRepository) {
        this.favouriteRepository = favouriteRepository;
    }

    public Favourite addToFavourite(Favourite favourite) {
        return favouriteRepository.save(favourite);
    }

    public List<Favourite> getFavouritesByCustomerId(Long customerId) {
        return favouriteRepository.findByCustomerId(customerId);
    }

    public Optional<Favourite> getFavouriteById(Long favId) {
        return favouriteRepository.findById(favId);
    }
    public void removeFromFavourite(Long favId) {
        favouriteRepository.deleteById(favId);
    }
}
