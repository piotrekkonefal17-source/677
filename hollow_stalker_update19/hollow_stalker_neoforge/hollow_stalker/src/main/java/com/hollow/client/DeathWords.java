package com.hollow.client;

import com.hollow.HollowMod;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

// "You never woke up." fades from 0 to 1 and back to 0 over 4 seconds on the death screen.
public class DeathWords {
    private static final ResourceLocation TEXT = ResourceLocation.fromNamespaceAndPath(HollowMod.ID, "textures/never.png");
    private static long start;

    static void register() {
        NeoForge.EVENT_BUS.addListener((ScreenEvent.Opening event) -> {
            if (event.getNewScreen() instanceof DeathScreen) start = Util.getMillis();
        });
        NeoForge.EVENT_BUS.addListener((ScreenEvent.Render.Post event) -> {
            if (!(event.getScreen() instanceof DeathScreen screen)) return;
            float t = (Util.getMillis() - start) / 1000F;
            if (t >= 4) return;
            float alpha = Mth.clamp(Math.min(t / 1.5F, (4 - t) / 1.5F), 0, 1);
            if (alpha <= 0.01F) return;
            int w = Math.min(502 / 2, screen.width - 20), h = w * 90 / 502;
            var g = event.getGuiGraphics();
            g.flush();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            g.setColor(1, 1, 1, alpha);
            g.blit(TEXT, (screen.width - w) / 2, screen.height / 4 + 122, w, h, 0, 0, 502, 90, 502, 90);
            g.setColor(1, 1, 1, 1);
            RenderSystem.disableBlend();
        });
    }
}
