// ForgetFavor.java
package YoungGifted.powers;

import YoungGifted.YoungGiftedProblem;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class ForgetFavor extends AbstractPower {
    public static final String POWER_ID = YoungGiftedProblem.makeID("ForgetFavor");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    // 每层减少的Sun层数
    private static final int SUN_REDUCTION_PER_STACK = 1;

    public ForgetFavor(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.type = PowerType.DEBUFF;
        this.amount = amount;  // 存储层数

        // 加载图片资源
        String path128 = "YoungGifted/img/powers/Bitch128.png";
        String path48 = "YoungGifted/img/powers/Bitch48.png";
        this.region128 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path128), 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path48), 0, 0, 32, 32);

        updateDescription();
    }

    @Override
    public void updateDescription() {
        this.description = String.format(DESCRIPTIONS[0], this.amount);
    }

    @Override
    public void stackPower(int stackAmount) {
        super.stackPower(stackAmount);
        updateDescription();
    }

    @Override
    public void renderAmount(SpriteBatch sb, float x, float y, Color c) {
        // 强制使用白色显示数值
        Color white = new Color(1.0F, 1.0F, 1.0F, 1.0F);
        FontHelper.renderFontRightTopAligned(sb, FontHelper.powerAmountFont,
                Integer.toString(this.amount), x, y, white);
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if (isPlayer) {
            flash();

            // 检查玩家是否有Sun能力
            Sun sunPower = (Sun) owner.getPower(Sun.POWER_ID);
            if (sunPower != null) {
                // 根据层数减少Sun能力
                int totalReduction = this.amount * SUN_REDUCTION_PER_STACK;
                sunPower.reduceAmount(totalReduction);
            }
        }
    }
}