package me.uxokpro1234.uxushud.gui;

import me.uxokpro1234.uxushud.UxusHud;
import me.uxokpro1234.uxushud.utils.HudTexts;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class HudEditor extends Screen {

    private enum Element { SPRINT, FPS, TPS, PING }

    private Element dragging = null;
    private int grabX, grabY;

    public HudEditor() {
        super(Component.literal("HUD Editor"));
    }

    private String label(Element e) {
        return switch (e) {
            case SPRINT -> HudTexts.SPRINT;
            case FPS -> HudTexts.fps();
            case TPS -> HudTexts.tps();
            case PING -> HudTexts.ping();
        };
    }

    private int getX(Element e) {
        return switch (e) {
            case SPRINT -> UxusHud.sprinthudx;
            case FPS -> UxusHud.fpsx;
            case TPS -> UxusHud.tpsx;
            case PING -> UxusHud.pingx;
        };
    }

    private int getY(Element e) {
        return switch (e) {
            case SPRINT -> UxusHud.sprinthudy;
            case FPS -> UxusHud.fpsy;
            case TPS -> UxusHud.tpsy;
            case PING -> UxusHud.pingy;
        };
    }

    private void setPos(Element e, int x, int y) {
        switch (e) {
            case SPRINT -> { UxusHud.sprinthudx = x; UxusHud.sprinthudy = y; }
            case FPS -> { UxusHud.fpsx = x; UxusHud.fpsy = y; }
            case TPS -> { UxusHud.tpsx = x; UxusHud.tpsy = y; }
            case PING -> { UxusHud.pingx = x; UxusHud.pingy = y; }
        }
    }

    private boolean inside(double mx, double my, Element e) {
        int x = getX(e), y = getY(e), w = font.width(label(e));
        return mx >= x - 2 && mx <= x + w + 2 && my >= y - 2 && my <= y + 10;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            for (Element e : Element.values()) {
                if (inside(event.x(), event.y(), e)) {
                    dragging = e;
                    grabX = (int) event.x() - getX(e);
                    grabY = (int) event.y() - getY(e);
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (dragging == null) return super.mouseDragged(event, dx, dy);
        setPos(dragging, (int) event.x() - grabX, (int) event.y() - grabY);
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        dragging = null;
        return super.mouseReleased(event);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0x88000000);

        for (Element e : Element.values()) {
            int x = getX(e), y = getY(e), w = font.width(label(e));
            graphics.fill(x - 2, y - 2, x + w + 2, y + 10, 0xAA171817);
            graphics.text(font, label(e), x, y, UxusHud.color, true);
        }

        graphics.centeredText(font, "HUD EDITOR", width / 2, 20, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        UxusHud.saveConfig();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
