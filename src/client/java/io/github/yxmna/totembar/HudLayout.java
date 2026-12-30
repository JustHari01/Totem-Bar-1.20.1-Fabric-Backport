package io.github.yxmna.totembar;

final class HudLayout {
    static int count(int inventory, int held, boolean stock) {
        return Math.min(10, Math.max(0, inventory - (stock ? held : 0)));
    }

    static boolean full(int index, int count, int held, boolean stock) {
        return stock || index >= count - held;
    }

    static int x(int right, int count, int index) {
        return right - 9 - (count - 1 - index) * 8;
    }

    static int offset(int base, int spacing, boolean air, float health, boolean raised, boolean mountHud) {
        int rows = air ? 1 : 0;
        if (health > 0) {
            rows += (int)Math.ceil(health / 20.0) - 1;
            if (mountHud) rows++;
        }
        return base + rows * spacing + (raised ? 2 : 0);
    }
}
