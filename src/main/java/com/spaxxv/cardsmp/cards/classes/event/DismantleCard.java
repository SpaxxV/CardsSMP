package com.spaxxv.cardsmp.cards.classes.event;

import com.spaxxv.cardsmp.abilities.Ability;
import com.spaxxv.cardsmp.abilities.AbilitySlot;
import com.spaxxv.cardsmp.cards.EventCard;
import com.spaxxv.cardsmp.data.DataMap;
import com.spaxxv.cardsmp.data.values.DataString;
import com.spaxxv.cardsmp.data.values.DataSubMap;

public class DismantleCard extends EventCard {
    private final Ability passiveAbility = new Ability()
            .setPassive(true)
            .setSlot(AbilitySlot.EVENTPASSIVE)
            .setAbilityData(new DataMap().set("player-hits", new DataSubMap()));

    private final Ability activeAbility = new Ability()
            .setSlot(AbilitySlot.EVENT)
            .setCooldown(getConfigInt("ability.cooldown"))
            .setDuration(getConfigInt("ability.duration"))
            .setAbilityData(new DataMap().set("targeted-player", new DataString()));

    @Override
    public String getName() {
        return "Dismantle";
    }
    @Override
    public String getID() {
        return "dismantle-card";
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
        return "\uE033";
    }
}
