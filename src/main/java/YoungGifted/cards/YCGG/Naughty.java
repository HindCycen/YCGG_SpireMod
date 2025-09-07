package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.powers.Sun;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

import static YoungGifted.YoungGiftedProblem.addTagsWord;

public class Naughty extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Naughty");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/YCGG/frozen_heart.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 0;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.BASIC;
    private static final CardTarget TARGET = CardTarget.SELF_AND_ENEMY;

    public Naughty() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseBlock = 3;
        this.block = this.baseBlock;
        this.baseMagicNumber = 1;
        this.magicNumber = this.baseMagicNumber;
        addTagsWord(this);
    }

    @Override
    public void upgrade() {
        this.upgradeName();
        this.upgradeBlock(1);
        this.upgradeMagicNumber(1);
    }

    @Override
    public void use(AbstractPlayer abstractPlayer, AbstractMonster abstractMonster) {
        addToBot(new GainBlockAction(abstractPlayer, block));

        // 检查 Sun 是否为负数
        Sun sunPower = (Sun) abstractPlayer.getPower(Sun.POWER_ID);
        if (sunPower == null || sunPower.amount >= 0) {
            addToBot(new ApplyPowerAction(abstractMonster, abstractPlayer,
                    new WeakPower(abstractMonster, this.magicNumber, false)));
        }
    }

    @Override
    public AbstractCard makeCopy() {
        return new Naughty();
    }
}
