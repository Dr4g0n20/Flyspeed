package net.dr4g0n20.flyspeed;

import java.util.Locale;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class FlySpeedPlugin extends JavaPlugin implements CommandExecutor {

    private static final float MIN_SPEED = 0.0F;
    private static final float MAX_SPEED = 1.0F;

    @Override
    public void onEnable() {
        if (getCommand("fspeed") != null) {
            getCommand("fspeed").setExecutor(this);
        } else {
            getLogger().severe("The fspeed command is missing from plugin.yml!");
        }
        getLogger().info("FlySpeed enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("FlySpeed disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Console usage: /fspeed <speed> <player>");
                return true;
            }

            Player player = (Player) sender;
            if (!player.hasPermission("flyspeed.use")) {
                player.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                return true;
            }

            player.sendMessage(ChatColor.GREEN + "Your flying speed is "
                    + ChatColor.YELLOW + formatSpeed(player.getFlySpeed()) + ChatColor.GREEN + ".");
            return true;
        }

        if (args.length != 1 && args.length != 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /fspeed [speed] [player]");
            return true;
        }

        Player target;
        if (args.length == 2) {
            if (!sender.hasPermission("flyspeed.others")) {
                sender.sendMessage(ChatColor.RED + "You do not have permission to change other players' flying speed.");
                return true;
            }

            target = getServer().getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "That player is not online.");
                return true;
            }
        } else {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Console usage: /fspeed <speed> <player>");
                return true;
            }

            if (!sender.hasPermission("flyspeed.use")) {
                sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                return true;
            }
            target = (Player) sender;
        }

        float speed;
        try {
            speed = Float.parseFloat(args[0]);
        } catch (NumberFormatException exception) {
            sender.sendMessage(ChatColor.RED + "Enter a number between 0.0 and 1.0.");
            return true;
        }

        if (Float.isNaN(speed) || Float.isInfinite(speed)
                || speed < MIN_SPEED || speed > MAX_SPEED) {
            sender.sendMessage(ChatColor.RED + "Flying speed must be between 0.0 and 1.0.");
            return true;
        }

        target.setFlySpeed(speed);
        target.sendMessage(ChatColor.GREEN + "Your flying speed was set to "
                + ChatColor.YELLOW + formatSpeed(speed) + ChatColor.GREEN + ".");

        if (sender != target) {
            sender.sendMessage(ChatColor.GREEN + "Set " + ChatColor.YELLOW + target.getName()
                    + ChatColor.GREEN + "'s flying speed to "
                    + ChatColor.YELLOW + formatSpeed(speed) + ChatColor.GREEN + ".");
        }
        return true;
    }

    private String formatSpeed(float speed) {
        return String.format(Locale.US, "%.2f", speed);
    }
}
