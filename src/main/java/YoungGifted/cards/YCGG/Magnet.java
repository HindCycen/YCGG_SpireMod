package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.cards.colorless.CoWave;
import YoungGifted.cards.colorless.FeWave;
import YoungGifted.cards.colorless.NiWave;
import YoungGifted.character.YCGG;
import YoungGifted.helper.PurgeSystem;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Magnet extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Magnet");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/magnetism.png");
    public static final CardType TYPE = CardType.POWER;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.UNCOMMON;
    private static final CardTarget TARGET = CardTarget.SELF;


    public Magnet() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
    }

    public AbstractCard makeCopy() {
        return new Magnet();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        PurgeSystem.queueCardForRemoval(this.uuid);
        if (this.upgraded) {
            addToBot(new AddCardToDeckAction(YoungGiftedProblem.upgrader(new FeWave())));
            addToBot(new AddCardToDeckAction(YoungGiftedProblem.upgrader(new CoWave())));
            addToBot(new AddCardToDeckAction(YoungGiftedProblem.upgrader(new NiWave())));
            addToBot(new MakeTempCardInHandAction(YoungGiftedProblem.upgrader(new FeWave())));
            addToBot(new MakeTempCardInHandAction(YoungGiftedProblem.upgrader(new CoWave())));
            addToBot(new MakeTempCardInHandAction(YoungGiftedProblem.upgrader(new NiWave())));
        } else {
            addToBot(new AddCardToDeckAction(new FeWave()));
            addToBot(new AddCardToDeckAction(new CoWave()));
            addToBot(new AddCardToDeckAction(new NiWave()));
            addToBot(new MakeTempCardInHandAction(new FeWave()));
            addToBot(new MakeTempCardInHandAction(new CoWave()));
            addToBot(new MakeTempCardInHandAction(new NiWave()));
        }
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
        }
        this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        this.initializeDescription();
    }

}
