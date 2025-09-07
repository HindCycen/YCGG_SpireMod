package YoungGifted.cards.YCGG;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.cards.colorless.CoWave;
import YoungGifted.character.YCGG;
import YoungGifted.helper.PurgeSystem;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class GiveWord extends CustomCard {
    public static final String ID = YoungGiftedProblem.makeID("GiveWord");
    public static final String IMG = YoungGiftedProblem.assetPath("img/1024Portraits/blue/skill/white_noise.png");
    public static final CardType TYPE = CardType.SKILL;
    private static final CardStrings cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
    public static final String NAME = cardStrings.NAME;
    public static final String DESCRIPTION = cardStrings.DESCRIPTION;
    private static final int COST = 1;
    private static final CardColor COLOR = YCGG.CardColorEnum.YCGG_LIME;
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;


    public GiveWord() {
        super(ID, NAME, IMG, COST, DESCRIPTION, TYPE, COLOR, RARITY, TARGET);
        this.exhaust = true;
    }

    public AbstractCard makeCopy() {
        return new GiveWord();
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        PurgeSystem.queueCardForRemoval(this.uuid);
        ArrayList<AbstractCard> cardPool = new ArrayList<>();
        cardPool.add(new BigDick());
        cardPool.add(new MotherFucker());
        cardPool.add(new Naughty());
        cardPool.add(new SmallDick());
        cardPool.add(new CoWave());
        addToBot(new AddCardToDeckAction(cardPool.get((int) (System.currentTimeMillis() % 5))));
        addToBot(new AddCardToDeckAction(new MidExamI()));
    }

    public void upgrade() {
        if (!this.upgraded) {
            upgradeName();
            upgradeBaseCost(0);
        }
    }
}
