package YoungGifted.character;

import YoungGifted.YoungGiftedProblem;
import YoungGifted.cards.YCGG.*;
import YoungGifted.modules.EnergyOrbCustomBlue;
import YoungGifted.relics.Cet4Book;
import basemod.abstracts.CustomPlayer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.screens.CharSelectInfo;

import java.util.ArrayList;

import static YoungGifted.character.YCGG.AbstractPlayerEnum.ycgg;

public class YCGG extends CustomPlayer {
    public static final CharacterStrings charStrings = CardCrawlGame.languagePack.getCharacterString(YoungGiftedProblem.makeID("YCGG"));

    public static final int ENERGY_PER_TURN = 3;
    public static final int START_HP = 91;
    public static final int START_GOLD = 99;
    public static final String[] orbTextures = {
            "images/ui/topPanel/blue/1.png",//4
            "images/ui/topPanel/blue/2.png",//2
            "images/ui/topPanel/blue/3.png",//3
            "images/ui/topPanel/blue/4.png",//5
            "images/ui/topPanel/blue/5.png",//1
            "images/ui/topPanel/blue/border.png",
            "images/ui/topPanel/blue/1d.png",
            "images/ui/topPanel/blue/2d.png",
            "images/ui/topPanel/blue/3d.png",
            "images/ui/topPanel/blue/4d.png",
            "images/ui/topPanel/blue/5d.png"
    };

    public YCGG(String name) {
        super(name, ycgg, new EnergyOrbCustomBlue(orbTextures, "images/ui/topPanel/energyBlueVFX.png"), null, null);
        this.drawX += 5.0F * Settings.scale;
        this.drawY += 7.0F * Settings.scale;

        this.dialogX = this.drawX + 0.0F * Settings.scale;
        this.dialogY = this.drawY + 170.0F * Settings.scale;

        initializeClass(YoungGiftedProblem.assetPath("/img/character/YCGG/Idle.png"),
                "images/characters/watcher/shoulder.png",
                "images/characters/defect/shoulder.png",
                YoungGiftedProblem.assetPath("/img/character/YCGG/corpse.png"),
                getLoadout(), 0.0F, -5.0F, 240.0F, 244.0F, new EnergyManager(ENERGY_PER_TURN));

    }

    @Override
    public void render(SpriteBatch sb) {
        super.render(sb);
    }

    public String getPortraitImageName() {
        return null;
    }

    public ArrayList<String> getStartingRelics() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add(Cet4Book.ID);
        return retVal;
    }

    public ArrayList<String> getStartingDeck() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add(GGStrike.ID);
        retVal.add(GGStrike.ID);
        retVal.add(GGStrike.ID);
        retVal.add(GGStrike.ID);
        retVal.add(GGDefend.ID);
        retVal.add(GGDefend.ID);
        retVal.add(GGDefend.ID);
        retVal.add(GGDefend.ID);
        retVal.add(WithSecondStrike.ID);
        retVal.add(Naughty.ID);
        retVal.add(Starter.ID);
        return retVal;
    }


    public CharSelectInfo getLoadout() {//todo
        return new CharSelectInfo(
                getLocalizedCharacterName(),
                charStrings.TEXT[0],
                START_HP,
                START_HP,
                3,
                START_GOLD,
                5,
                this,
                getStartingRelics(),
                getStartingDeck(),
                false);
    }

    @Override
    public String getTitle(PlayerClass playerClass) {
        return charStrings.NAMES[1];
    }

    @Override
    public AbstractCard.CardColor getCardColor() {
        return CardColorEnum.YCGG_LIME;
    }

    @Override
    public AbstractCard getStartCardForEvent() {
        return new WithSecondStrike();
    }

    @Override
    public Color getCardTrailColor() {
        return Color.SKY.cpy();
    }

    @Override
    public int getAscensionMaxHPLoss() {
        return 0;
    }

    @Override
    public BitmapFont getEnergyNumFont() {
        return FontHelper.energyNumFontBlue;
    }

    @Override
    public void doCharSelectScreenSelectEffect() {
        CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.MED, ScreenShake.ShakeDur.SHORT, true);
    }

    @Override
    public String getCustomModeCharacterButtonSoundKey() {
        return "ATTACK_HEAVY";
    }

    @Override
    public String getLocalizedCharacterName() {
        return charStrings.NAMES[0];
    }

    @Override
    public AbstractPlayer newInstance() {
        return new YCGG(this.name);
    }

    @Override
    public String getSpireHeartText() {
        return CardCrawlGame.languagePack.getEventString("YoungGifted:SpireHeart_YCGG").DESCRIPTIONS[0];
    }


    @Override
    public Color getSlashAttackColor() {
        return Color.SKY;
    }


    @Override
    public String getVampireText() {
        return CardCrawlGame.languagePack.getEventString("YoungGifted:Vampires_YCGG").DESCRIPTIONS[0];
    }

    @Override
    public Color getCardRenderColor() {
        return Color.SKY;
    }


    @Override
    public AbstractGameAction.AttackEffect[] getSpireHeartSlashEffect() {
        return new AbstractGameAction.AttackEffect[]{AbstractGameAction.AttackEffect.SLASH_HEAVY, AbstractGameAction.AttackEffect.FIRE, AbstractGameAction.AttackEffect.SLASH_DIAGONAL, AbstractGameAction.AttackEffect.SLASH_HEAVY, AbstractGameAction.AttackEffect.FIRE, AbstractGameAction.AttackEffect.SLASH_DIAGONAL
        };
    }

    public void damage(DamageInfo info) {
        super.damage(info);
    }


    public static class AbstractPlayerEnum {
        @SpireEnum
        public static AbstractPlayer.PlayerClass ycgg;
    }

    public static class CardColorEnum {
        @SpireEnum
        public static AbstractCard.CardColor YCGG_LIME;
    }

    public static class PlayerLibraryEnum {
        @SpireEnum
        public static CardLibrary.LibraryType YCGG_LIME;
    }
}

