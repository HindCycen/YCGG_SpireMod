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

import java.util.Random;

public class Starter extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Starter");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/blue/skill/boot_sequence.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.ENEMY;


    public Starter() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new Starter();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        PurgeSystem.queueCardForRemoval(this.uuid);
        addToBot(new AddCardToDeckAction(new WhereIsFe3O4()));
        addToBot(new AddCardToDeckAction(new GiveWord()));
        addToBot(new AddCardToDeckAction(new MiHoYo()));
        addToBot(new AddCardToDeckAction(new MightyEagle()));
        if (this.upgraded) {
            Cet4Book.STRENGTH_AMT += new Random().nextInt(5) + 1;
            Cet4Book.DEXTERITY_AMT += new Random().nextInt(5) + 1;
            Cet4Book.HEALTH_AMT += new Random().nextInt(5) + 1;
            Cet4Book.SUN_AMT += new Random().nextInt(5) + 1;
        }
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
            this.initializeDescription();
        }
    }
}
