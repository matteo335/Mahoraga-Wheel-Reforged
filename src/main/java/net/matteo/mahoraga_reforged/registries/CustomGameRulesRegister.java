package net.matteo.mahoraga_reforged.registries;

import net.minecraft.world.level.GameRules;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CustomGameRulesRegister {
    public static final GameRules.Key<GameRules.BooleanValue> KEEP_ADAPTATIONS_ON_DEATH;
    public static final GameRules.Key<GameRules.BooleanValue> KEEP_GOLDEN_WHEEL;
    public static final GameRules.Key<GameRules.BooleanValue> CAN_ADAPT_TO_BLOCK_BREAKING;
    public static final GameRules.Key<GameRules.BooleanValue> CAN_ADAPT_UNARMED_DAMAGE;
    public static final GameRules.Key<GameRules.IntegerValue> MAX_ADAPT_LEVEL;
    public static final GameRules.Key<GameRules.IntegerValue> ADAPT_SPEED;
    public static final GameRules.Key<GameRules.IntegerValue> ADAPTATION_DELAY_FACTOR;
    public static final GameRules.Key<GameRules.BooleanValue> ALLOW_ENLIGHTMENT;

    static {
        KEEP_ADAPTATIONS_ON_DEATH = GameRules.register("keepAdaptationsOnDeath", GameRules.Category.PLAYER, GameRules.BooleanValue.create(false));
        KEEP_GOLDEN_WHEEL = GameRules.register("keepGoldenWheel", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));
        CAN_ADAPT_TO_BLOCK_BREAKING = GameRules.register("canAdaptToBlockBreaking", GameRules.Category.PLAYER, GameRules.BooleanValue.create(false));
        CAN_ADAPT_UNARMED_DAMAGE = GameRules.register("canAdaptUnarmedDamage", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));
        MAX_ADAPT_LEVEL = GameRules.register("maxAdaptLevel", GameRules.Category.PLAYER, GameRules.IntegerValue.create(5));
        ADAPT_SPEED = GameRules.register("adaptSpeed", GameRules.Category.PLAYER, GameRules.IntegerValue.create(10));
        ADAPTATION_DELAY_FACTOR = GameRules.register("adaptationDelayFactor", GameRules.Category.PLAYER, GameRules.IntegerValue.create(100));
        ALLOW_ENLIGHTMENT = GameRules.register("allowEnlightment", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));
    }
}
