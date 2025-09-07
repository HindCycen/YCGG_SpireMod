package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.helper.Flags;
import YoungGifted.helper.PurgeSystem;
import YoungGifted.relics.Cet4Book;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class NiggerBook extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("NiggerBook");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/purple/skill/crescendo.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;

    public NiggerBook() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new NiggerBook();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        PurgeSystem.queueCardForRemoval(this.uuid);
        Cet4Book.STRENGTH_AMT++;
        addToBot(new AddCardToDeckAction(this.upgraded ? YoungGiftedProblem.upgrader(new MightyClassmates()) : new MightyClassmates()));
    }

    public void triggerOnGlowCheck() {
        // this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        if (Flags.ifMidII) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        }

    }

    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) {
            return false;
        } else if (!Flags.ifMidII) {
            this.cantUseMessage = cardStrings.UPGRADE_DESCRIPTION;
            return false;
        } else {
            return true;
        }
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
        }
    }
}
