package de.knifemod;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record GiveKnifePayload(int index) implements CustomPayload {
    public static final CustomPayload.Id<GiveKnifePayload> ID =
            new CustomPayload.Id<>(Identifier.of("knifemod", "give_knife"));
    public static final PacketCodec<RegistryByteBuf, GiveKnifePayload> CODEC =
            PacketCodec.tuple(PacketCodecs.VAR_INT, GiveKnifePayload::index, GiveKnifePayload::new);

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() { return ID; }
}
