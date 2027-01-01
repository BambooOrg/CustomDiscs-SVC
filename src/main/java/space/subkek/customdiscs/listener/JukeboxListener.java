package space.subkek.customdiscs.listener;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.world.ChunkUnloadEvent;
import space.subkek.customdiscs.LavaPlayerManagerImpl;

public final class JukeboxListener implements Listener {
  @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
  public void onJukeboxBreak(final BlockBreakEvent event) {
    final var block = event.getBlock();
    if (block.getType() != Material.JUKEBOX) return;
    final var manager = LavaPlayerManagerImpl.getInstanceOrNull();
    if (manager != null && manager.hasActivePlayers()) {
      manager.stopPlaying(block);
    }
  }

  @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
  public void onJukeboxExplode(final EntityExplodeEvent event) {
    final var manager = LavaPlayerManagerImpl.getInstanceOrNull();
    if (manager == null || !manager.hasActivePlayers()) return;
    for (final var explodedBlock : event.blockList()) {
      if (explodedBlock.getType() == Material.JUKEBOX) {
        manager.stopPlaying(explodedBlock);
      }
    }
  }

  @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
  public void onJukeboxBlockExplode(final BlockExplodeEvent event) {
    final var manager = LavaPlayerManagerImpl.getInstanceOrNull();
    if (manager == null || !manager.hasActivePlayers()) return;
    for (final var explodedBlock : event.blockList()) {
      if (explodedBlock.getType() == Material.JUKEBOX) {
        manager.stopPlaying(explodedBlock);
      }
    }
  }

  @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
  public void onJukeboxBurn(final BlockBurnEvent event) {
    final var block = event.getBlock();
    if (block.getType() != Material.JUKEBOX) return;
    final var manager = LavaPlayerManagerImpl.getInstanceOrNull();
    if (manager != null && manager.hasActivePlayers()) {
      manager.stopPlaying(block);
    }
  }

  @EventHandler(priority = EventPriority.MONITOR)
  public void onChunkUnload(final ChunkUnloadEvent event) {
    final var manager = LavaPlayerManagerImpl.getInstanceOrNull();
    if (manager != null && manager.hasActivePlayers()) {
      manager.stopPlayingInChunk(event.getChunk());
    }
  }
}
