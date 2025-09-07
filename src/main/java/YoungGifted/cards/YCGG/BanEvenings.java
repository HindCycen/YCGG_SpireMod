package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.character.YCGG;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;
import java.util.List;

public class BanEvenings extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("BanEvenings");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/red/skill/second_wind.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.UNCOMMON;
    private static final CardTarget TARGET = CardTarget.SELF;

    public BanEvenings() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.baseBlock = 5;
        this.block = this.baseBlock;
    }

    public AbstractCard makeCopy() {
        return new BanEvenings();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        List<AbstractCard> cardsToExhaust = new ArrayList<>();
        for (AbstractCard card : p.hand.group) {
            if (card.cardID.equals(YoungGiftedProblem.makeID("EveningStudy"))) {
                cardsToExhaust.add(card);
            }
        }
        for (AbstractCard card : cardsToExhaust) {
            addToBot(new ExhaustSpecificCardAction(card, p.hand));
            addToBot(new GainBlockAction(p, p, this.block));
        }
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeBlock(2);
        }
    }
}
