package raclette;

import java.util.ArrayList;
import java.util.List;

/**
 * Doublure de test de type « fake » : une vraie implémentation, simplifiée, qui garde
 * les convives en mémoire au lieu de les écrire dans un fichier.
 */
class InMemoryGuestRepository implements GuestRepository {

    private final List<Guest> guests = new ArrayList<>();

    InMemoryGuestRepository(Guest... guests) {
        this.guests.addAll(List.of(guests));
    }

    @Override
    public List<Guest> findAll() {
        return List.copyOf(guests);
    }

    @Override
    public void save(Guest guest) {
        guests.add(guest);
    }
}
