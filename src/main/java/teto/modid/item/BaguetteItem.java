package teto.modid.item;

import net.minecraft.server.level.ServerLevel;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import teto.modid.entity.ModEntities;
import teto.modid.entity.TetoEntity;

public class BaguetteItem extends Item {

    public BaguetteItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand
    ) {

        ItemStack stack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {

            TetoEntity teto = ModEntities.KASANE_TETO.create(
                    serverLevel
            );

            if (teto != null) {

                Vec3 look = player.getLookAngle();

                double x = player.getX() + look.x * 1.5D;
                double y = player.getY();
                double z = player.getZ() + look.z * 1.5D;

                teto.moveTo(
                        x,
                        y,
                        z,
                        player.getYRot(),
                        0.0F
                );

                teto.setOwner(player);

                // Расходуем Багет только после успешного появления.
                if (serverLevel.addFreshEntity(teto)
                        && !player.getAbilities().instabuild) {

                    stack.shrink(1);
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(
                stack,
                level.isClientSide()
        );
    }
}