package pt.nitroito.tooltips.component;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ChargedProjectiles;
import org.jetbrains.annotations.NotNull;
import pt.nitroito.tooltips.Tooltips;
import pt.nitroito.tooltips.TooltipsConfig;
import pt.nitroito.tooltips.utils.UtilsGraphics;
import pt.nitroito.tooltips.utils.UtilsMisc;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;


public class ChargedProjectilesTooltipComponent implements CustomTooltipComponent {
    private final ChargedProjectiles projectiles;

    public ChargedProjectilesTooltipComponent(ItemStack stack) {
        this.projectiles = stack.get(DataComponents.CHARGED_PROJECTILES);
    }

    @Override
    public int getHeight(@NotNull Font font) {
        return font.lineHeight+1;
    }

    @Override
    public int getWidth(@NotNull Font font) {
        int textWidth = font.width(this.projectiles.items().getFirst().create().getItemName());
        int prefixWidth = font.width(Component.translatable(Tooltips.MOD_ID+".tooltip.projectile").append(": "));
        if (this.projectiles.size()==1){
            return prefixWidth+textWidth;
        }else{
            return prefixWidth+font.width(Component.literal("X x "))+textWidth;
        }
    }

    @Override
    public void renderTooltip(GuiGraphicsExtractor graphics, Font font, int x, int y, int w, int h) {
        MutableComponent projectileName = this.projectiles.items().getFirst().create().getItemName().copy();
        MutableComponent projectileComponent = Component.translatable(Tooltips.MOD_ID+".tooltip.projectile").append(": ").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY));

        if (this.projectiles.size()>1){
            MutableComponent projectileCount = Component.literal(String.valueOf(projectiles.items().size()));
            projectileComponent.append(projectileCount.setStyle(Style.EMPTY.withColor(ChatFormatting.GOLD)));
            projectileComponent.append(Component.literal(" x ").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)));
        }
        projectileComponent.append(projectileName.setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)));
        graphics.text(font, projectileComponent, x, y, -1, true);
    }

    public static boolean includeChargedProjectilesTooltipComponent(ItemStack itemStack) {
        boolean hasProjectiles = itemStack.has(DataComponents.CHARGED_PROJECTILES);
        ChargedProjectiles projectilesData = itemStack.get(DataComponents.CHARGED_PROJECTILES);
        return hasProjectiles && projectilesData!=null && !projectilesData.items().isEmpty();
    }
}
