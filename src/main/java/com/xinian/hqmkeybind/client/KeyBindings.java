package com.xinian.hqmkeybind.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.xinian.hqmkeybind.HqmKeybind;
import com.xinian.hqmkeybind.common.network.PacketManager;
import com.xinian.hqmkeybind.common.network.packets.PacketOpenQuestbook;
import hardcorequesting.common.forge.items.QuestBookItem;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {

    public static final KeyMapping QUESTBOOK_KEY = new KeyMapping(
            "key.hqmkeybind.open_questbook",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_GRAVE_ACCENT,
            "key.categories.hqmkeybind"
    );

    public static void register(final RegisterKeyMappingsEvent event) {
        event.register(QUESTBOOK_KEY);
    }

    public static void registerKeyInputs() {
        MinecraftForge.EVENT_BUS.register(new KeyInputHandler());
    }

    public static class KeyInputHandler {
        @SubscribeEvent
        public void onKeyInput(InputEvent.Key event) {
            if (QUESTBOOK_KEY.consumeClick()) {
                LocalPlayer player = Minecraft.getInstance().player;
                if (player != null) {
                    ItemStack mainHandItem = player.getMainHandItem();
                    if (mainHandItem.getItem() instanceof QuestBookItem) {
                        player.closeContainer();
                    } else {
                        HqmKeybind.LOGGER.debug("Sending open questbook packet");
                        PacketManager.INSTANCE.sendToServer(new PacketOpenQuestbook());
                    }
                }
            }
        }
    }
}
