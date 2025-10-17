package com.xinian.hqmkeybind.common.network.packets;

import net.minecraft.network.FriendlyByteBuf;


public class PacketOpenQuestbook {

    public PacketOpenQuestbook() {

    }


    public static PacketOpenQuestbook decode(FriendlyByteBuf buf) {
        return new PacketOpenQuestbook();
    }


    public void encode(FriendlyByteBuf buf) {

    }
}