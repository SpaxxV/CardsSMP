package com.spaxxv.cardsmp.items.classes;

import com.spaxxv.cardsmp.CardSMP;
import com.spaxxv.cardsmp.cards.CardInstance;
import com.spaxxv.cardsmp.cards.CardManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemRarity;

public class CardTapeItem extends BasicItem {
    public CardTapeItem(NamespacedKey id) {
        super(id, Material.SLIME_BALL);
        setMaxStack(1);
        setRarity(ItemRarity.RARE);
    }
    @Override
    public void onInteract(PlayerInteractEvent event) {
        CardSMP.instance.getLogger().info("Card Tape received event. Right click? " + event.getAction().isRightClick());
        if (event.getAction().isRightClick()) {
            event.setCancelled(true);
            if (CardManager.hasCard(event.getPlayer())) {
                CardInstance currentCard = CardManager.getCard(event.getPlayer());
                if (currentCard != null && currentCard.tearLevel > 0) {
                    currentCard.tearLevel--;
                    CardManager.equipCard(event.getPlayer(), currentCard, true);
                    String m = "";
                    if (currentCard.tearLevel == 1) m = " It is now Like New.";
                    if (currentCard.tearLevel == 2) m = " It is now Worn.";
                    if (currentCard.tearLevel == 3) m = " It is now Torn.";
                    event.getPlayer().sendMessage(Component.text("Your card was repaired!" + m).color(NamedTextColor.GREEN));
                    if (event.getPlayer().getGameMode() != GameMode.CREATIVE) event.getItem().subtract();
                } else {
                    event.getPlayer().sendMessage(Component.text("Your card does not need repaired!").color(NamedTextColor.RED));
                }
            } else {
                event.getPlayer().sendMessage(Component.text("You do not have a card to repair!").color(NamedTextColor.RED));
            }
        }
    }
    @Override
    public String getItemName() {
        return "Card Tape";
    }
}
