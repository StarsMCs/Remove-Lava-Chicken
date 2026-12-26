package xin.starsmc.removelavachicken;

import org.bukkit.entity.Chicken;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class RemoveLavaChicken extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDeath(EntityDeathEvent event) {
        if (!(event.getEntity() instanceof Zombie zombie) || zombie.isAdult()) return;
        if (!(zombie.getVehicle() instanceof Chicken)) return;
        event.getDrops().removeIf(item -> "music_disc_lava_chicken".equals(item.getType().getKey().getKey()));
    }
}
