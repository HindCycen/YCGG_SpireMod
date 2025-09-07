package YoungGifted.helper;

import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class PurgeSystem {
    private static final Set<UUID> cardsToRemove = new HashSet<>();

    public static void queueCardForRemoval(UUID cardUUID) {
        cardsToRemove.add(cardUUID);
    }

    public static void processRemovals() {
        if (cardsToRemove.isEmpty()) return;

        AbstractDungeon.player.masterDeck.group.removeIf(card ->
                cardsToRemove.contains(card.uuid)
        );

        cardsToRemove.clear();
    }
}
