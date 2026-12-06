package com.example.minimalbob;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

public class BobCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "minimalbob";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/minimalbob [on|off]";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        boolean newValue;
        if (args.length > 0 && args[0].equalsIgnoreCase("on")) {
            newValue = true;
        } else if (args.length > 0 && args[0].equalsIgnoreCase("off")) {
            newValue = false;
        } else {
            newValue = !MinimalViewBobbing.enabled;
        }
        MinimalViewBobbing.setEnabled(newValue);
        sender.addChatMessage(new ChatComponentText(
            EnumChatFormatting.AQUA + "[MinimalBob] " + EnumChatFormatting.WHITE
                + "Minimal view bobbing " + (newValue
                    ? EnumChatFormatting.GREEN + "enabled"
                    : EnumChatFormatting.RED + "disabled")));
    }
}
