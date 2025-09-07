package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.powers.Semen;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class SmallDick extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("SmallDick");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/YCGG/quest_card_dk_reward.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.COMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;


    public SmallDick() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseMagicNumber = 4;
        this.magicNumber = this.baseMagicNumber;
        YoungGiftedProblem.addTagsWord(this);
    }

    public AbstractCard makeCopy() {
        return new SmallDick();
    }

    @Override
    public void upgrade() {
        this.upgradeName();
        this.upgradeMagicNumber(3);
    }

    @Override
    public void use(AbstractPlayer abstractPlayer, AbstractMonster abstractMonster) {
        addToBot(new ApplyPowerAction(abstractMonster, abstractPlayer, new Semen(abstractMonster, this.magicNumber)));
    }
}
