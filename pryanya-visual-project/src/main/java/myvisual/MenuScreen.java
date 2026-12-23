package myvisual;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class MenuScreen extends Screen {
    private static final int W = 312, H = 204;

    public MenuScreen() {
        super(Text.literal("Пряня Визуал"));
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        int x = (width - W) / 2, y = (height - H) / 2;
        c.fill(x, y, x + W, y + H, 0xE0151520);
        c.fillGradient(x, y, x + W, y + 22, 0xFF000000 | Module.color(), 0xFF222233);
        c.drawCenteredTextWithShadow(textRenderer, title, width / 2, y + 7, 0xFFFFFFFF);

        Module[] all = Module.values();
        for (int i = 0; i < all.length; i++) {
            int bx = bx(i), by = by(i);
            boolean hover = inside(mouseX, mouseY, bx, by);
            int color = all[i].on ? ((hover ? 0xFF000000 : 0xCC000000) | Module.color()) : (hover ? 0xFF444455 : 0xFF2A2A38);
            c.fill(bx, by, bx + 98, by + 20, color);
            c.drawCenteredTextWithShadow(textRenderer, all[i].title, bx + 49, by + 6, 0xFFFFFFFF);
        }
        int y2 = y + H - 22;
        c.fill(x + 7, y2, x + W - 7, y2 + 16, 0xFF000000 | Module.color());
        c.drawCenteredTextWithShadow(textRenderer, "Сменить цвет меню", width / 2, y2 + 4, 0xFFFFFFFF);
        c.fill(x + 7, y2 - 20, x + W - 7, y2 - 4, 0xFF000000 | Module.COLORS[Module.fogIndex]);
        c.drawCenteredTextWithShadow(textRenderer, "Цвет тумана", width / 2, y2 - 16, 0xFFFFFFFF);
        c.drawCenteredTextWithShadow(textRenderer, "T - двигать HUD", width / 2, y + H + 6, 0xFFFFFFFF);
    }

    private int bx(int i) { return (width - W) / 2 + 7 + (i % 3) * 100; }
    private int by(int i) { return (height - H) / 2 + 28 + (i / 3) * 24; }

    private boolean inside(double mx, double my, int x, int y) {
        return mx >= x && mx < x + 98 && my >= y && my < y + 20;
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        Module[] all = Module.values();
        for (int i = 0; i < all.length; i++) {
            if (button == 0 && inside(mx, my, bx(i), by(i))) {
                all[i].on = !all[i].on;
                return true;
            }
        }
        int x = (width - W) / 2, y2 = (height - H) / 2 + H - 22;
        if (button == 0 && mx >= x + 7 && mx < x + W - 7 && my >= y2 && my < y2 + 16) {
            Module.colorIndex = (Module.colorIndex + 1) % Module.COLORS.length;
            return true;
        }
        if (button == 0 && mx >= x + 7 && mx < x + W - 7 && my >= y2 - 20 && my < y2 - 4) {
            Module.fogIndex = (Module.fogIndex + 1) % Module.COLORS.length;
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close();
            return true;
        }
        if (key == GLFW.GLFW_KEY_T) {
            client.setScreen(new HudEditScreen());
            return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public boolean shouldPause() { return false; }
}
