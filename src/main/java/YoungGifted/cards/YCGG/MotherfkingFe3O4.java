package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.helper.PurgeSystem;
import YoungGifted.relics.Cet4Book;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class MotherfkingFe3O4 extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("MotherfkingFe3O4");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/curse/decay.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;

    public MotherfkingFe3O4() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new MotherfkingFe3O4();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        PurgeSystem.queueCardForRemoval(this.uuid);
        Cet4Book.STRENGTH_AMT = 0;
        addToBot(new AddCardToDeckAction(this.upgraded ? YoungGiftedProblem.upgrader(new TalkWithTeachers()) : new TalkWithTeachers()));
        addToBot(new AddCardToDeckAction(this.upgraded ? YoungGiftedProblem.upgrader(new ClassmatesCrazy()) : new ClassmatesCrazy()));
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
        }
    }
}
