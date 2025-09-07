package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

public class Focus extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Focus");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/YCGG/blood_differ.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.UNCOMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;
    private boolean flag;


    public Focus() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseMagicNumber = 99;
        this.flag = false;
        this.exhaust = true;
        this.magicNumber = this.baseMagicNumber;
    }

    public AbstractCard makeCopy() {
        return new Focus();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        if (flag) {
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 1, false), 1));
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 1, false), 1));
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 1, false), 1));
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 1, false), 1));
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 1, false), 1));
        }
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 99, false), 99));
        addToBot(new ApplyPowerAction(m, p, new VulnerablePower(m, 99, false), 99));
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeMagicNumber(1);
            this.flag = true;
            this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
            this.initializeDescription();
        }
    }
}
