package net.witcher_rpg.compat.jewelry;

import net.jewelry.gems.GemComponents;
import net.jewelry.gems.GemCut;
import net.jewelry.gems.SocketsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class JewelrySmithingSupport {
    // Slot type and count always come from the result item's defaults.
    // Gems from the base item are kept and moved into those slots.
    public static boolean transferSockets(ItemStack base, ItemStack result) {
        SocketsComponent defaults = result.getItem().getComponents().get(GemComponents.SOCKETS);
        if (defaults == null || defaults.count() == 0) return false;

        List<RegistryEntry<GemCut>> gems = new ArrayList<>();
        SocketsComponent baseSockets = base.get(GemComponents.SOCKETS);
        if (baseSockets != null) {
            for (var socket : baseSockets.sockets()) {
                socket.gem().ifPresent(gems::add);
            }
        }

        List<SocketsComponent.Socket> merged = new ArrayList<>(defaults.sockets());
        for (int i = 0; i < merged.size() && i < gems.size(); i++) {
            merged.set(i, merged.get(i).with(gems.get(i)));
        }

        SocketsComponent target = new SocketsComponent(merged);
        if (Objects.equals(result.get(GemComponents.SOCKETS), target)) return false;
        result.set(GemComponents.SOCKETS, target);
        return true;
    }
}
