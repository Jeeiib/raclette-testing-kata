package raclette;

import java.util.List;

/** Stockage des convives. */
public interface GuestRepository {

    /** @return les convives, dans l'ordre où ils ont été enregistrés. */
    List<Guest> findAll();

    void save(Guest guest);
}
