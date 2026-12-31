package com.spaxxv.cardsmp.util;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class Cooldown {
    private static final Map<String, Cooldown> allCooldowns = new HashMap<>();
    private final Map<NamespacedKey, Integer> cooldowns = new HashMap<>();
    private Cooldown() {}
    private static Cooldown getCooldownMap(Player p) {
        String id = p.getPlayerProfile().getId().toString();
        if (!allCooldowns.containsKey(id)) {
            allCooldowns.put(id, new Cooldown());
        }
        return allCooldowns.get(id);
    }
    public static void setCooldown(Player p, NamespacedKey c, int t) {
        getCooldownMap(p).cooldowns.put(c, t);
    }
    public static int getCooldown(Player p, NamespacedKey c) {
        return getCooldownMap(p).cooldowns.get(c);
    }
    public static boolean onCooldown(Player p, NamespacedKey c) {
        return getCooldownMap(p).cooldowns.containsKey(c);
    }
    public static void tick() {
        for (Cooldown player : allCooldowns.values()) {
            for (Map.Entry<NamespacedKey, Integer> cooldown : player.cooldowns.entrySet()) {
                int val = cooldown.getValue();
                if (val-- == 0) player.cooldowns.remove(cooldown.getKey());
                cooldown.setValue(val);
            }
        }
    }
}
