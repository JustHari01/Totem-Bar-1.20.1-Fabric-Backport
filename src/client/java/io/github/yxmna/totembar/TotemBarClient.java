package io.github.yxmna.totembar;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.GameMode;

public class TotemBarClient implements ClientModInitializer {

	private static final Identifier TEX_FULL   = new Identifier("totembar", "textures/gui/sprites/totem.png");
	private static final Identifier TEX_EMPTY  = new Identifier("totembar", "textures/gui/sprites/totem_empty.png");

	@Override
	public void onInitializeClient() {
		TotemBarConfig.load();
		HudRenderCallback.EVENT.register((ctx, tickDelta) -> {
			render(ctx);
		});
	}


	private static void render(DrawContext ctx) {
		if (TotemBarConfig.enabled) {
			MinecraftClient client = MinecraftClient.getInstance();
			if (client.player == null || client.options.hudHidden) return;
			var im = client.interactionManager;
			if (im != null) {
				GameMode gm = im.getCurrentGameMode();
				if (gm == GameMode.CREATIVE || gm == GameMode.SPECTATOR) {
					return;
				}
			}

			int totInventory = countTotems(client);
			int handTotems   = countHandTotems(client);
			drawIcons(ctx, totInventory, handTotems);
		}
	}


	private static void drawIcons(DrawContext ctx, int totInventory, int hand) {
        MinecraftClient client = MinecraftClient.getInstance();
        boolean stock = TotemBarConfig.renderMode == TotemBarConfig.RenderMode.INVENTORY_ONLY;
        int total = HudLayout.count(totInventory, hand, stock);
        int right = client.getWindow().getScaledWidth() / 2 + 91;
        int y = client.getWindow().getScaledHeight() - 49 - getTotemBarYOffset(client, 10);
        for (int i = 0; i < total; i++) {
            Identifier tex = HudLayout.full(i, total, hand, stock) ? TEX_FULL : TEX_EMPTY;
            ctx.drawTexture(tex, HudLayout.x(right, total, i), y, 0f, 0f, 9, 9, 9, 9);
        }
    }

	private static int getTotemBarYOffset(MinecraftClient client, int spacing) {
		if (client.player == null || client.options.hudHidden) return 0;
        Entity vehicle = client.player.getVehicle();
        float hearts = vehicle instanceof LivingEntity mount ? mount.getMaxHealth() : 0;
        boolean air = client.player.isSubmergedInWater() || client.player.getAir() < client.player.getMaxAir();
        return HudLayout.offset(TotemBarConfig.yOffset, spacing, air, hearts,
                FabricLoader.getInstance().isModLoaded("raised"),
                FabricLoader.getInstance().isModLoaded("bettermounthud"));
    }

	/* ---------- counts ---------- */

	private static int countTotems(MinecraftClient cl) {
		if (cl.player == null || cl.options.hudHidden) return 0;
		return cl.player.getInventory().count(Items.TOTEM_OF_UNDYING);
	}

	private static int countHandTotems(MinecraftClient cl) {
		if (cl.player == null || cl.options.hudHidden) return 0;
		int h = 0;
		if (cl.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) h++;
		if (cl.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING))  h++;
		return h;
	}


}
