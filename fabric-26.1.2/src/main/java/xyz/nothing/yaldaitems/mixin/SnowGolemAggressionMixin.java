package xyz.nothing.yaldaitems.mixin;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SnowGolem.class)
public abstract class SnowGolemAggressionMixin{

    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void yaldaItems$makeHostileToPlayers(CallbackInfo ci) {
        SnowGolem self = (SnowGolem) (Object) this;

        GoalSelector targetSelector = ((MobTargetSelectorAccessor) self).yaldaItems$getTargetSelector();
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                self,
                Player.class,
                true,  // mustSee
                false  // mustReach
        ));

    }
}