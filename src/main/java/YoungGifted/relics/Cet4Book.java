package YoungGifted.relics;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.helper.Flags;
import YoungGifted.powers.Sun;
import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.screens.DeathScreen;

public class Cet4Book extends CustomRelic {
    private static final String OUTLINE_PATH = "YoungGifted/img/relics/cultistMask.png";
    private static final String IMG_PATH = "YoungGifted/img/relics/cultistMask.png";
    public static String ID = YoungGiftedProblem.makeID("Cet4Book");
    public static int HEALTH_AMT = 1;
    public static int STRENGTH_AMT = 0;
    public static int DEXTERITY_AMT = 0;
    public static int SUN_AMT = 0;

    public Cet4Book() {
        super(ID, new Texture(IMG_PATH), RelicTier.STARTER, LandingSound.MAGICAL);
    }

    public void refreshStats() {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        this.initializeTips();
    }

    // 在适当的地方调用，例如：
    @Override
    public void onPlayerEndTurn() {
        refreshStats();
    }

    public String getUpdatedDescription() {
        return String.format(this.DESCRIPTIONS[0], HEALTH_AMT, STRENGTH_AMT, DEXTERITY_AMT, SUN_AMT);
    }

    public void atPreBattle() {
        this.flash();
        this.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, this));
        AbstractPlayer p = AbstractDungeon.player;
        if (p.currentHealth > 0) {
            p.heal(HEALTH_AMT);
        }
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, STRENGTH_AMT), STRENGTH_AMT));
        addToBot(new ApplyPowerAction(p, p, new DexterityPower(p, DEXTERITY_AMT), STRENGTH_AMT));
        addToBot(new ApplyPowerAction(p, p, new Sun(p, SUN_AMT), STRENGTH_AMT));
    }

    public void onUnequip() {
        AbstractDungeon.player.isDead = true;
        AbstractDungeon.deathScreen = new DeathScreen(AbstractDungeon.getMonsters());
    }

    public void onPlayCard(AbstractCard c, AbstractMonster m) {
        if (c.hasTag(YoungGiftedProblem.WORD)) Flags.wordsCount++;
    }

    public void onVictory() {
        refreshStats();
    }

    public AbstractRelic makeCopy() {
        return new Cet4Book();
    }
}
