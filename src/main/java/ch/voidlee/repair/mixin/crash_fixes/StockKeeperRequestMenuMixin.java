package ch.voidlee.repair.mixin.crash_fixes;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.AllMenuTypes;
import com.simibubi.create.content.logistics.stockTicker.StockKeeperRequestMenu;
import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import com.simibubi.create.foundation.gui.menu.MenuBase;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/10471
@Mixin(StockKeeperRequestMenu.class)
public abstract class StockKeeperRequestMenuMixin extends MenuBase<StockTickerBlockEntity> {
    protected StockKeeperRequestMenuMixin(MenuType<?> type, int id, Inventory inv, FriendlyByteBuf extraData) {
        super(type, id, inv, extraData);
    }

    @ModifyReturnValue(method = "create", at = @At("RETURN"), remap = false)
    private static AbstractContainerMenu create_repair$correctMenu(AbstractContainerMenu original,
                                                                   @Local(argsOnly = true) int pContainerId,
                                                                   @Local(argsOnly = true) Inventory pPlayerInventory,
                                                                   @Local(argsOnly = true) StockTickerBlockEntity stockTickerBlockEntity) {
        return new StockKeeperRequestMenu(AllMenuTypes.STOCK_KEEPER_REQUEST.get(), pContainerId, pPlayerInventory, stockTickerBlockEntity);
    }
}