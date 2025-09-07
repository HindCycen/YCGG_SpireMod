package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.powers.Semen;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class WipeOutSemen extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("WipeOutSemen");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/YCGG/quest_card_dk.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.COMMON;
    private static final CardTarget TARGET = CardTarget.SELF_AND_ENEMY;


    public WipeOutSemen() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseBlock = 7;
        this.block = this.baseBlock;
        this.baseMagicNumber = 8;
        this.magicNumber = this.baseMagicNumber;
    }

    public AbstractCard makeCopy() {
        return new WipeOutSemen();
    }

    @Override
    public void upgrade() {
        this.upgradeName();
        this.upgradeBlock(4);
        this.upgradeMagicNumber(-2);
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

    @Override
    public void use(AbstractPlayer abstractPlayer, AbstractMonster abstractMonster) {
        addToBot(new GainBlockAction(abstractPlayer, this.block));
        if (abstractMonster.hasPower(Semen.POWER_ID) && YoungGiftedProblem.getCreatureSemenAmount(abstractMonster) >= this.magicNumber) {
            addToBot(new ApplyPowerAction(abstractMonster, abstractPlayer, new Semen(abstractMonster, -this.magicNumber)));
            addToBot(new GainEnergyAction(1));
        }
    }
}
