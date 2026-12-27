
protected ItemStack createGuiItem(final Material mat, @NotNull Home home, boolean showManageHint) {
    ItemStack item = new ItemStack(mat, 1);
    ItemMeta meta = item.getItemMeta();

    // Setup item display name
    Objects.requireNonNull(meta).setDisplayName(home.getName());

    List<String> lore = new ArrayList<>();

    // Home description
    if (home.getDescription() != null && !home.getDescription().trim().isEmpty()) {
        lore.add(ChatColor.GRAY + home.getDescription());
    }

    // World name
    org.bukkit.World world = Bukkit.getWorld(UUID.fromString(home.getWorld()));
    String worldName = world != null ? world.getName() : "Unknown";

    lore.add(ChatColor.GRAY + "World: " + ChatColor.WHITE + worldName);

    // Home coordinates
    lore.add(ChatColor.GRAY + "X: " + ChatColor.WHITE + (int) Math.floor(home.getX())
            + ChatColor.GRAY + "  Y: " + ChatColor.WHITE + (int) Math.floor(home.getY())
            + ChatColor.GRAY + "  Z: " + ChatColor.WHITE + (int) Math.floor(home.getZ()));

    // Management hint
    if (showManageHint) {
        String hint = ChatColor.translateAlternateColorCodes(
                '&',
                ConfigUtil.getConfig().getString("manageHomeHint", defaultManageHomeHint)
        );

        if (!hint.trim().isEmpty()) {
            lore.add(hint);
        }
    }

    meta.setLore(lore);

    // Persist the home to the item
    NamespacedKey homeKey = new NamespacedKey(SetHomesTwo.instance(), "home");
    meta.getPersistentDataContainer().set(homeKey, new PersistentHome(), home);

    // Apply item meta
    item.setItemMeta(meta);

    return item;
}
