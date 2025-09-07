package YoungGifted.powers;

import YoungGifted.YoungGiftedProblem;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;

import java.util.HashMap;
import java.util.Map;

public class Sun extends AbstractPower {
    public static String POWER_ID = YoungGiftedProblem.makeID("Sun");
    public static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;
    private final Map<AbstractCard, int[]> originalValues = new HashMap<>(); // 存储卡牌原始数值 [damage, block, magic]

    public Sun(AbstractCreature owner, int Amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.type = PowerType.BUFF;
        this.amount = Amount;
        this.canGoNegative = true;
        String path128 = "YoungGifted/img/powers/Sun128.png";
        String path48 = "YoungGifted/img/powers/Sun48.png";
        this.region128 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path128), 0, 0, 84, 84);
        this.region48 = new TextureAtlas.AtlasRegion(ImageMaster.loadImage(path48), 0, 0, 32, 32);
        updateDescription();
        updateExistingWords(Amount);
    }

    public void updateDescription() {
        this.description = String.format(DESCRIPTIONS[0], this.amount);
    }

    public void reduceAmount(int reduceBy) {
        this.amount -= reduceBy;
        updateDescription();

        // 更新卡牌数值
        for (CardGroup group : new CardGroup[]{
                AbstractDungeon.player.hand,
                AbstractDungeon.player.discardPile,
                AbstractDungeon.player.drawPile,
                AbstractDungeon.player.exhaustPile}) {
            for (AbstractCard card : group.group) {
                if (YoungGiftedProblem.checkIsWord(card)) {
                    YoungGiftedProblem.updateWordCardValues(card, -reduceBy);
                }
            }
        }

        // 检查是否需要移除
        if (this.amount <= 0) {
            addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, this.ID));
        }
    }

    // 修改 updateExistingWords 方法，记录原始值
    private void updateExistingWords(int amount) {
        for (CardGroup group : new CardGroup[]{
                AbstractDungeon.player.hand,
                AbstractDungeon.player.discardPile,
                AbstractDungeon.player.drawPile,
                AbstractDungeon.player.exhaustPile}) {
            for (AbstractCard card : group.group) {
                if (YoungGiftedProblem.checkIsWord(card)) {
                    // 记录原始值（仅第一次）
                    if (!originalValues.containsKey(card)) {
                        originalValues.put(card, new int[]{
                                card.baseDamage,
                                card.baseBlock,
                                card.baseMagicNumber
                        });
                    }
                    // 应用增益
                    YoungGiftedProblem.updateWordCardValues(card, amount);
                }
            }
        }
    }

    @Override
    public void onInitialApplication() {
        // 首次应用时记录原始值
        for (CardGroup group : new CardGroup[]{
                AbstractDungeon.player.hand,
                AbstractDungeon.player.discardPile,
                AbstractDungeon.player.drawPile}) {
            for (AbstractCard card : group.group) {
                if (YoungGiftedProblem.checkIsWord(card) && !originalValues.containsKey(card)) {
                    originalValues.put(card, new int[]{
                            card.baseDamage,
                            card.baseBlock,
                            card.baseMagicNumber
                    });
                }
            }
        }
    }

    @Override
    public void onCardDraw(AbstractCard card) {
        if (YoungGiftedProblem.checkIsWord(card) && !originalValues.containsKey(card)) {
            originalValues.put(card, new int[]{
                    card.baseDamage,
                    card.baseBlock,
                    card.baseMagicNumber
            });
            YoungGiftedProblem.updateWordCardValues(card, this.amount);
        }
    }

    // 修改 onVictory 方法
    @Override
    public void onVictory() {
        // 恢复所有卡牌的原始数值
        for (Map.Entry<AbstractCard, int[]> entry : originalValues.entrySet()) {
            AbstractCard card = entry.getKey();
            int[] values = entry.getValue();

            // 直接设置基础值和当前值
            card.baseDamage = values[0];
            card.damage = values[0];

            card.baseBlock = values[1];
            card.block = values[1];

            card.baseMagicNumber = values[2];
            card.magicNumber = values[2];

            // 重置修改状态
            card.isDamageModified = false;
            card.isBlockModified = false;
            card.isMagicNumberModified = false;

            card.initializeDescription();
        }
        originalValues.clear();
        this.amount = 0;
    }

    @Override
    public void stackPower(int stackAmount) {
        super.stackPower(stackAmount);
        updateDescription();
        if (this.amount == 0) {
            addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, this.ID));
        }
    }

    @Override
    public void renderAmount(SpriteBatch sb, float x, float y, Color c) {
        if (this.amount < 0) {
            // 负数用红色显示
            Color red = Color.RED.cpy();
            FontHelper.renderFontRightTopAligned(sb, FontHelper.powerAmountFont,
                    Integer.toString(this.amount), x, y, red);
        } else {
            // 正数用绿色显示
            Color green = Color.GREEN.cpy();
            FontHelper.renderFontRightTopAligned(sb, FontHelper.powerAmountFont,
                    Integer.toString(this.amount), x, y, green);
        }
    }
}
