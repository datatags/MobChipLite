package me.gamercoder215.mobchip.abstraction.v26_4;

import com.google.common.collect.ImmutableBiMap;
import me.gamercoder215.mobchip.abstraction.ChipUtilFactory;
import me.gamercoder215.mobchip.abstraction.v26_3.ChipUtil26_3;
import me.gamercoder215.mobchip.ai.goal.Pathfinder;
import me.gamercoder215.mobchip.ai.goal.PathfinderRangedAttack;
import net.minecraft.world.entity.ai.goal.Goal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Frostbite;
import org.bukkit.entity.IceBall;
import org.bukkit.projectiles.ProjectileSource;

import java.util.function.IntSupplier;

public class ChipUtil26_4 extends ChipUtil26_3 {
    public static ChipUtil26_4 instance() {
        return (ChipUtil26_4) ChipUtilFactory.getChipUtil();
    }

    protected ChipUtil26_4(ImmutableBiMap.Builder<Class<? extends Entity>, Class<? extends net.minecraft.world.entity.Entity>> entityMap) {
        super(entityMap
                .put(Frostbite.class, net.minecraft.world.entity.monster.zombie.Frostbite.class)
                .put(IceBall.class, net.minecraft.world.entity.projectile.throwableitemprojectile.IceBall.class)
        );
    }

    public ChipUtil26_4() {
        this(ImmutableBiMap.builder());
    }

    @Override
    public Pathfinder createPathfinderRangedAttack(ProjectileSource m, Goal g) {
        int min = getObject(g, "attackIntervalMin", IntSupplier.class).getAsInt();
        int max = getObject(g, "attackIntervalMax", IntSupplier.class).getAsInt();

        return new PathfinderRangedAttack(m, speedMod(g), getFloat(g, "attackRadius"), min, max);
    }
}
