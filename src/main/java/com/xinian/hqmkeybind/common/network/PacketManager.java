package com.xinian.hqmkeybind.common.network;

import com.xinian.hqmkeybind.HqmKeybind;
import com.xinian.hqmkeybind.common.network.packets.PacketOpenQuestbook;
import hardcorequesting.common.forge.event.EventTrigger;
import hardcorequesting.common.forge.network.GeneralUsage;
import hardcorequesting.common.forge.quests.QuestingData;
import hardcorequesting.common.forge.quests.QuestingDataManager;
import hardcorequesting.common.forge.team.PlayerEntry;
import hardcorequesting.common.forge.util.Translator;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class PacketManager {

    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(HqmKeybind.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void init() {
        int id = 0;
        INSTANCE.registerMessage(id++, PacketOpenQuestbook.class,
                PacketOpenQuestbook::encode,
                PacketOpenQuestbook::decode,
                (packet, context) -> {
                    context.get().enqueueWork(() -> {
                        ServerPlayer player = context.get().getSender();
                        if (player == null) {
                            return;
                        }

                        QuestingDataManager questingData = QuestingDataManager.getInstance();


                        if (!questingData.isQuestActive()) {
                            player.sendSystemMessage(Translator.translatable("hqm.message.noQuestYet"));
                            return;
                        }


                        EventTrigger.instance().onBookOpening(new EventTrigger.BookOpeningEvent(player.getUUID(), false, true));


                        QuestingData data = questingData.getQuestingData(player);
                        PlayerEntry entry = data.getTeam().getEntry(player.getUUID());

                        if (entry != null) {

                            GeneralUsage.sendOpenBook(player, false);
                        } else {
                            player.sendSystemMessage(Component.translatable("hqm.message.bookNoPlayer"));
                        }
                    });
                    context.get().setPacketHandled(true);
                }
        );
    }
}