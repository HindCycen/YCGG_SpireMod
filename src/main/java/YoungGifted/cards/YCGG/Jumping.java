package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.helper.Flags;
import YoungGifted.helper.PurgeSystem;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Jumping extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("Jumping");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/blue/attack/ftl.png");
    public static final CardType TYPE = CardType.ATTACK;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 0;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.ALL_ENEMY;


    public Jumping() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseDamage = 50;
        this.damage = this.baseDamage;
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new Jumping();
    }

    public void triggerOnGlowCheck() {
        // this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        if (Flags.wordsCount >= 50) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        }

    }

    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) {
            return false;
        } else if (Flags.wordsCount < 50) {
            this.cantUseMessage = String.format(cardStrings.UPGRADE_DESCRIPTION, Flags.wordsCount);
            return false;
        } else {
            return true;
        }
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAllEnemiesAction(p, this.damage, this.damageTypeForTurn, AbstractGameAction.AttackEffect.SLASH_HEAVY));
        addToBot(new AddCardToDeckAction(new FinalExamII()));
        Flags.ifJumping = true;
        PurgeSystem.queueCardForRemoval(this.uuid);
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeDamage(10);
        }
    }
}
