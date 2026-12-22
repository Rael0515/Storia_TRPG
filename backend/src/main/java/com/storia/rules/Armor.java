package com.storia.rules;

// 방어구별 AC와 필요 근력
public enum Armor {
    NONE(10, DexterityRule.FULL, 0),
    LEATHER(11, DexterityRule.FULL, 0),
    SCALE_MAIL(14, DexterityRule.UP_TO_TWO, 0),
    CHAIN_MAIL(16, DexterityRule.IGNORED, 13);

    private enum DexterityRule { FULL, UP_TO_TWO, IGNORED }

    private final int baseArmorClass;
    private final DexterityRule dexterityRule;
    private final int requiredStrength;

    Armor(int baseArmorClass, DexterityRule dexterityRule, int requiredStrength) {
        this.baseArmorClass = baseArmorClass;
        this.dexterityRule = dexterityRule;
        this.requiredStrength = requiredStrength;
    }

    public int armorClass(int dexterityModifier) {
        return baseArmorClass + switch (dexterityRule) {
            case FULL -> dexterityModifier;
            case UP_TO_TWO -> Math.min(dexterityModifier, 2);
            // 중갑은 음수 보정치도 무시 -> min(보정치, 0)으로 처리하면 AC가 깎임
            case IGNORED -> 0;
        };
    }

    public int requiredStrength() {
        return requiredStrength;
    }
}
