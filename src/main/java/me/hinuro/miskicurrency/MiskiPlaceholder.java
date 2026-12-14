package me.hinuro.miskicurrency;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

public final class MiskiPlaceholder extends PlaceholderExpansion {
    private final MiskiCurrency plugin;
    public MiskiPlaceholder(MiskiCurrency plugin) { this.plugin = plugin; }
    @Override public String getIdentifier() { return "miskicurrency"; }
    @Override public String getAuthor() { return "Hinuro"; }
    @Override public String getVersion() { return plugin.getDescription().getVersion(); }
    @Override public boolean persist() { return true; }
    @Override public String onRequest(OfflinePlayer player, String params) {
        if (player == null || !params.equalsIgnoreCase("balance")) return null;
        String name = player.getName() == null ? player.getUniqueId().toString() : player.getName();
        return String.valueOf(plugin.getBalanceForPlaceholder(player, name));
    }
}
