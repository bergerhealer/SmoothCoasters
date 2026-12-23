package me.m56738.smoothcoasters.common;

import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.Nullable;

public class SmoothCoastersDebugHudEntry implements DebugScreenEntry {
    private static final DebugGroup GROUP = DebugGroup.Builder.titled("SmoothCoasters").build();

    @Override
    public void display(DebugScreenDisplayer lines, @Nullable Level world, @Nullable LevelChunk clientChunk, @Nullable LevelChunk chunk) {
        SmoothCoasters sc = SmoothCoasters.getInstance();
        lines.addFactToGroup(GROUP, "Version", fact -> fact.value(sc.getVersion()));
        lines.addFactToGroup(GROUP, "Protocol", fact -> fact.value("V" + SmoothCoasters.NETWORK_VERSION));
        lines.addFactToGroup(GROUP, "Status", fact -> fact.value(sc.isEnabled() ? "Enabled" : "Server not supported"));
    }

    @Override
    public boolean isAllowed(boolean reducedDebugInfo) {
        return true;
    }
}
