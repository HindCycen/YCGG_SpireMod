package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import YoungGifted.powers.Semen;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BigDick extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("BigDick");
    public static final String IMG = YoungGiftedProblem.assetPath("img/cards/power_uncommon_blockswallow.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = -1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.RARE;
    private static final CardTarget TARGET = CardTarget.ALL_ENEMY;


    public BigDick() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseMagicNumber = 5;
        this.magicNumber = this.baseMagicNumber;
        YoungGiftedProblem.addTagsWord(this);
    }

    public AbstractCard makeCopy() {
        return new BigDick();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        int effectCount = this.energyOnUse;
        if(!freeToPlayOnce){
            p.energy.use(energyOnUse);
        }
        if (p.hasRelic("Chemical X")) {
            effectCount += 2;
            p.getRelic("Chemical X").flash();
        }

        for (int i = 0; i < effectCount; i++) {
            AbstractMonster target = AbstractDungeon.getMonsters().getRandomMonster(null, true);
            if (target != null && !target.isDeadOrEscaped()) {
                addToBot(new ApplyPowerAction(
                        target,
                        p,
                        new Semen(target, this.magicNumber),
                        this.magicNumber,
                        true,
                        AbstractGameAction.AttackEffect.NONE));
            }
        }
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeMagicNumber(3);
        }
    }
}
