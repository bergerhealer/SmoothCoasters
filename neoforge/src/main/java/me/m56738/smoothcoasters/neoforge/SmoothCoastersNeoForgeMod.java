package me.m56738.smoothcoasters.neoforge;

import me.m56738.smoothcoasters.common.CameraMixinInterface;
import me.m56738.smoothcoasters.common.MathUtil;
import me.m56738.smoothcoasters.common.SmoothCoasters;
import me.m56738.smoothcoasters.common.SmoothCoastersDebugHudEntry;
import me.m56738.smoothcoasters.neoforge.network.NeoForgeCustomPayloadRegistrar;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@Mod(SmoothCoasters.MOD_ID)
public class SmoothCoastersNeoForgeMod {
    private final Quaternionf cameraRotation = new Quaternionf();
    private final Vector3f cameraAngles = new Vector3f();

    public SmoothCoastersNeoForgeMod(ModContainer modContainer, IEventBus modBus) {
        SmoothCoasters.setInstance(new SmoothCoasters(modContainer.getModInfo().getVersion().toString()));
        modBus.addListener(RegisterPayloadHandlersEvent.class, this::onRegisterPayloadHandlers);
        modBus.addListener(RegisterKeyMappingsEvent.class, this::onRegisterKeyMappings);
        modBus.addListener(RegisterEvent.class, this::onRegister);

        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, this::onClientTickPost);
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, ViewportEvent.ComputeCameraAngles.class, this::onComputeCameraAngles);
    }

    private void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
        SmoothCoasters.getInstance().registerCustomPayloadTypes(new NeoForgeCustomPayloadRegistrar(event.registrar("1").optional()));
    }

    private void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        SmoothCoasters.getInstance().registerKeyMappings(new NeoForgeKeyMappingRegistrar(event));
    }

    private void onClientTickPost(ClientTickEvent.Post event) {
        SmoothCoasters.getInstance().tick();
    }

    private void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        if (!((CameraMixinInterface) event.getCamera()).smoothcoasters$getCameraRotation(cameraRotation)) {
            return;
        }
        MathUtil.getCameraAngles(cameraRotation, cameraAngles);
        event.setYaw(cameraAngles.x);
        event.setPitch(cameraAngles.y);
        event.setRoll(cameraAngles.z);
    }

    private void onRegister(RegisterEvent event) {
        event.register(ClientRegistries.DEBUG_SCREEN_ENTRY, Identifier.fromNamespaceAndPath("smoothcoasters", "smoothcoasters_version"), SmoothCoastersDebugHudEntry::new);
    }
}
