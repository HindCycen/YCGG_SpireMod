package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.helper.Flags;
import YoungGifted.helper.PurgeSystem;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Vacation extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Vacation");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/green/skill/expertise.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;


    public Vacation() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new Vacation();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        Flags.ifMidI = false;
        Flags.ifMidII = false;
        Flags.ifFinalI = false;
        Flags.ifFinalII = false;
        Flags.ifJumping = false;
        Flags.ifChosenCharacter = false;
        Flags.ifWrittenScript = false;
        Flags.ifGraduateShow = false;
        Flags.wordsCount = 0;
        PurgeSystem.queueCardForRemoval(this.uuid);
        addToBot(new AddCardToDeckAction(new Starter()));
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeBaseCost(0);
        }
    }
}
