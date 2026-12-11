package com.electrifiedded.runicdungeons.command;

import com.electrifiedded.runicdungeons.PlayerData;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

import java.util.Arrays;
import java.util.List;

/** /dungeonscore (ds, dscore) shows your score, /setdungeonscore &lt;score&gt; (sds, sdscore) sets it (op). */
public class CommandDungeonScore extends CommandBase {
    private final boolean set;

    public CommandDungeonScore(boolean set) {
        this.set = set;
    }

    @Override
    public String getName() {
        return set ? "setdungeonscore" : "dungeonscore";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return set ? "setdungeonscore <score>" : "dungeonscore";
    }

    @Override
    public List<String> getAliases() {
        return set ? Arrays.asList("sdscore", "sds") : Arrays.asList("dscore", "ds");
    }

    @Override
    public int getRequiredPermissionLevel() {
        return set ? 2 : 0;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayer player)) {
            sender.sendMessage(new TextComponentString("Silly Console, only Players can use this Command!"));
            return;
        }
        if (!set) {
            sender.sendMessage(new TextComponentString("Your current score is " + PlayerData.getDungeonScore(player)));
            return;
        }
        if (args.length < 1) throw new WrongUsageException(getUsage(sender));
        int score = parseInt(args[0]);
        PlayerData.setDungeonScore(player, score);
        sender.sendMessage(new TextComponentString("Set your score to " + score));
    }
}
