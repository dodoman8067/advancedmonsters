package kro.dodoworld.advancedmonsters.system.entity.ability;

import net.kyori.adventure.text.Component;
import net.minecraft.world.entity.LivingEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SoulOrb {
    private static final HashMap<UUID, String> orbs = new HashMap<>();

    public static void placeOrb(Location location, Entity entity){
        ArmorStand stand = location.getWorld().spawn(location, ArmorStand.class);
        stand.setInvisible(true);
        stand.setMarker(true);
        stand.setGravity(false);
        stand.customName(Component.text("Soul Orb"));
        orbs.put(stand.getUniqueId(), entity.getName());
    }

    public static UUID getNearestOrb(Location location, double maxDistance) {
        UUID nearest = null;
        double best = maxDistance * maxDistance;

        for (UUID uuid : orbs.keySet()) {
            Entity orb = Bukkit.getEntity(uuid);
            if (orb == null || !orb.getWorld().equals(location.getWorld())) continue;

            double distance = orb.getLocation().distanceSquared(location);
            if (distance <= best) {
                best = distance;
                nearest = uuid;
            }
        }
        return nearest;
    }

    public static HashMap<UUID, String> getOrbs() {
        return orbs;
    }

    public static void removeOrb(UUID uuid){
        Entity entity = Bukkit.getEntity(uuid);
        if(entity == null) return;
        entity.remove();
        orbs.remove(uuid);
    }

    public static void tick(){
        // spawn particles for orbs
    }
}
