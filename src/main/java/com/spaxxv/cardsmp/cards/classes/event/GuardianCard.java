package com.spaxxv.cardsmp.cards.classes.event;

import com.spaxxv.cardsmp.abilities.Ability;
import com.spaxxv.cardsmp.abilities.AbilitySlot;
import com.spaxxv.cardsmp.cards.EventCard;
import com.spaxxv.cardsmp.trust.TrustedPlayer;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Collection;

public class GuardianCard extends EventCard {
    private final Ability passiveAbility = new Ability()
            .setPassive(true)
            .setSlot(AbilitySlot.EVENTPASSIVE);

    private final Ability activeAbility = new Ability()
            .setSlot(AbilitySlot.EVENT)
            .setCooldown(getConfigInt("ability.cooldown"))
            .setDuration(getConfigInt("ability.duration"))
            .setActivate(event -> {
                event.player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, getConfigInt("ability.duration"), 0));
                Collection<Player> players = event.player.getWorld().getNearbyEntitiesByType(Player.class, event.player.getLocation(), getConfigDouble("ability.radius"));
                for (Player player : players) {
                    if (!TrustedPlayer.hasTrust(event.player, player) && !player.equals(event.player)) {
                        player.addPotionEffect(new PotionEffect(PotionEffectType.MINING_FATIGUE, getConfigInt("ability.duration"), 2));
                        player.showElderGuardian();
                    }
                }
            });

    @Override
    public String getName() {
        return "Guardian";
    }
    @Override
    public String getID() {
        return "guardian-card";
    }
    @Override
    public final Ability passive() {
        return passiveAbility;
    }
    @Override
    public final Ability ability1() {
        return activeAbility;
    }
    @Override
    public String iconCharFor(int tearState) {
        return "\uE034";
    }
}
