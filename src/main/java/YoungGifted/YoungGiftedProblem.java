package YoungGifted;


import YoungGifted.cards.YCGG.*;
import YoungGifted.cards.colorless.CoWave;
import YoungGifted.cards.colorless.FeWave;
import YoungGifted.cards.YCGG.MightyClassmates;
import YoungGifted.cards.colorless.NiWave;
import YoungGifted.cards.curses.EveningStudy;
import YoungGifted.character.YCGG;
import YoungGifted.helper.PurgeSystem;
import YoungGifted.powers.Semen;
import YoungGifted.relics.Cet4Book;
import basemod.BaseMod;
import basemod.ModPanel;
import basemod.abstracts.CustomCard;
import basemod.helpers.RelicType;
import basemod.interfaces.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import com.google.gson.Gson;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.*;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.potions.AbstractPotion;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


@SpireInitializer
public class YoungGiftedProblem implements
        PostInitializeSubscriber,
        EditCardsSubscriber,
        EditStringsSubscriber,
        AddAudioSubscriber,
        EditRelicsSubscriber,
        EditKeywordsSubscriber,
        PotionGetSubscriber,
        EditCharactersSubscriber,
        PostBattleSubscriber {
    public static final Logger logger = LogManager.getLogger(YoungGiftedProblem.class.getSimpleName());
    public static final String MODNAME = "YoungGifted";
    public static final String AUTHOR = "Rita";
    public static final String DESCRIPTION = "Porting Warlord Emblem to latest version.";
    public static final Color YCGG_Color = new Color(0.171F, 0.722F, 0.722F, 1.0F);
    public static String MOD_ID = "YoungGifted";
    public static String DK_bgImg = assetPath("img/character/YCGG/Portrait.png");

    @SpireEnum
    public static AbstractCard.CardTags WORD;

    public YoungGiftedProblem() {
        logger.debug("Constructor started.");
        BaseMod.subscribe(this);
        //CaseMod.subscribe(this);

        BaseMod.addColor(YCGG.CardColorEnum.YCGG_LIME,
                YCGG_Color, YCGG_Color, YCGG_Color, YCGG_Color, YCGG_Color, YCGG_Color, YCGG_Color,
                assetPath("img/cardui/512/bg_attack_lime.png"),
                assetPath("img/cardui/512/bg_skill_lime.png"),
                assetPath("img/cardui/512/bg_power_lime.png"),
                assetPath("img/cardui/512/card_lime_orb.png"),
                assetPath("img/cardui/1024/bg_attack_lime.png"),
                assetPath("img/cardui/1024/bg_skill_lime.png"),
                assetPath("img/cardui/1024/bg_power_lime.png"),
                assetPath("img/cardui/1024/card_lime_orb.png"),
                assetPath("img/cardui/512/card_lime_small_orb.png")
        );

        logger.debug("Constructor finished.");
    }

    public static CustomCard upgrader(CustomCard card) {
        card.upgrade();
        return card;
    }

    public static AbstractCard upgrader(AbstractCard card) {
        card.upgrade();
        return card;
    }

    public static String makeID(String id) {
        return MOD_ID + ":" + id;
    }

    public static boolean checkIsWord(AbstractCard c) {
        return (AbstractDungeon.player != null && c.hasTag(WORD));
    }

    public static void addTagsWord(AbstractCard c) {
        c.tags.add(WORD);
    }

    public static int getCreatureSemenAmount(AbstractMonster monster) {
        return monster.powers.stream()
                .filter(p -> p instanceof Semen)
                .mapToInt(p -> p.amount)
                .sum();
    }

    public static void updateWordCardValues(AbstractCard card, int delta) {
        // 记录当前是否已修改的状态
        boolean wasDamageModified = card.isDamageModified;
        boolean wasBlockModified = card.isBlockModified;
        boolean wasMagicModified = card.isMagicNumberModified;

        // 更新基础值
        card.baseDamage += delta;
        card.baseBlock += delta;
        card.baseMagicNumber += delta;

        // 同步当前值
        card.damage = card.baseDamage;
        card.block = card.baseBlock;
        card.magicNumber = card.baseMagicNumber;

        // 恢复修改状态（仅当之前已修改时才保持修改状态）
        card.isDamageModified = wasDamageModified || delta != 0;
        card.isBlockModified = wasBlockModified || delta != 0;
        card.isMagicNumberModified = wasMagicModified || delta != 0;

        card.initializeDescription();
    }

    public static String assetPath(String path) {
        return MOD_ID + "/" + path;
    }

    public static void initialize() {
        logger.info("========================= 开始初始化 =========================");
        new YoungGiftedProblem();
        logger.info("========================= 初始化完成 =========================");
    }

    @Override
    public void receivePostInitialize() {
        Texture badgeTexture = new Texture(assetPath("/img/badge.png"));
        ModPanel settingsPanel = new ModPanel();
        BaseMod.registerModBadge(badgeTexture, MODNAME, AUTHOR, DESCRIPTION, settingsPanel);

        //todo：用BaseMod.addPotion(ReserveRunePotion.class,DeathKnight_Color,RuneShadow_Color,Transparent_Color, YoungGiftedProblem.makeID("ReserveRunePotion"),AbstractPlayerEnum.YCGG);形式的句子在这里添加药水

    }


    @Override
    public void receiveEditCharacters() {
        logger.info("========================= 开始加载人物 =========================");

        logger.info(YCGG.charStrings.NAMES[1]);
        BaseMod.addCharacter(new YCGG(YCGG.charStrings.NAMES[1]), assetPath("/img/character/YCGG/dkButton.png"), DK_bgImg, YCGG.AbstractPlayerEnum.ycgg);
    }

    @Override
    public void receivePostBattle(AbstractRoom room) {
        PurgeSystem.processRemovals();
    }

    @Override
    public void receiveAddAudio() {
    }


    @Override
    public void receiveEditCards() {
        logger.debug("receiveEditCards started.");
        List<CustomCard> cards = new ArrayList<>();
        //TODO: 用cards.add(new card())格式的语句在这里添加卡牌
        cards.add(new GGStrike());
        cards.add(new GGDefend());
        cards.add(new WithSecondStrike());
        cards.add(new Naughty());
        cards.add(new SmallDick());
        cards.add(new WipeOutSemen());
        cards.add(new DickStrike());
        cards.add(new MotherFucker());
        cards.add(new VOA());
        cards.add(new Royalty());
        cards.add(new BigDick());
        cards.add(new ForgettingFavor());
        cards.add(new ThatIsTrue());
        cards.add(new Shoot());
        cards.add(new DickSuck());
        cards.add(new EveningStudy());
        cards.add(new Pretend());
        cards.add(new Focus());
        cards.add(new Graduate());
        cards.add(new FeWave());
        cards.add(new CoWave());
        cards.add(new NiWave());
        cards.add(new Magnet());
        cards.add(new GraduateShow());
        cards.add(new FinalExamII());
        cards.add(new FinalExamI());
        cards.add(new Jumping());
        cards.add(new MightyClassmates());
        cards.add(new NiggerBook());
        cards.add(new MightyEagle());
        cards.add(new WriteScript());
        cards.add(new TalkWithTeachers());
        cards.add(new ClassmatesCrazy());
        cards.add(new MiHoYo());
        cards.add(new ChooseCharacter());
        cards.add(new MotherfkingFe3O4());
        cards.add(new BanEvenings());
        cards.add(new WhereIsFe3O4());
        cards.add(new EatPeople());
        cards.add(new MidExamII());
        cards.add(new MidExamI());
        cards.add(new GiveWord());
        cards.add(new Starter());
        cards.add(new Vacation());
        for (CustomCard card : cards) {
            BaseMod.addCard(card);
            UnlockTracker.unlockCard(card.cardID);
        }

        logger.debug("receiveEditCards finished.");
    }

    @Override
    public void receivePotionGet(AbstractPotion abstractPotion) {
    }

    @Override
    public void receiveEditRelics() {
        logger.debug("receiveEditRelics started.");
        //TODO:用BaseMod.addRelic(new Relics(), RelicType.SHARED);的格式在这里添加遗物
        BaseMod.addRelic(new Cet4Book(), RelicType.SHARED);

        logger.debug("receiveEditRelics finished.");
    }


    private Settings.GameLanguage languageSupport() {
        if (Settings.language == Settings.GameLanguage.ZHS) {
            return Settings.language;
        }
        return Settings.GameLanguage.ENG;
    }

    public void receiveEditStrings() {
        Settings.GameLanguage language = languageSupport();

        // Load english first to avoid crashing if translation doesn't exist for something
        loadLocStrings(Settings.GameLanguage.ENG);
        if (!language.equals(Settings.GameLanguage.ENG)) {
            loadLocStrings(language);
        }

    }

    private void loadLocStrings(Settings.GameLanguage language) {
        String path = "localization/" + language.toString().toLowerCase() + "/";

        BaseMod.loadCustomStringsFile(EventStrings.class, assetPath(path + "EventStrings.json"));
        BaseMod.loadCustomStringsFile(UIStrings.class, assetPath(path + "UIStrings.json"));
        BaseMod.loadCustomStringsFile(PotionStrings.class, assetPath(path + "PotionStrings.json"));
        BaseMod.loadCustomStringsFile(CardStrings.class, assetPath(path + "CardStrings.json"));
        BaseMod.loadCustomStringsFile(PowerStrings.class, assetPath(path + "PowerStrings.json"));
        BaseMod.loadCustomStringsFile(RelicStrings.class, assetPath(path + "RelicStrings.json"));
        BaseMod.loadCustomStringsFile(CharacterStrings.class, assetPath(path + "CharacterStrings.json"));
        BaseMod.loadCustomStringsFile(OrbStrings.class, assetPath(path + "OrbStrings.json"));


    }

    private void loadLocKeywords(Settings.GameLanguage language) {

    }

    @Override
    public void receiveEditKeywords() {
        Gson gson = new Gson();

        String json = Gdx.files.internal("YoungGifted/localization/zhs/KeywordStrings.json")
                .readString(String.valueOf(StandardCharsets.UTF_8));
        Keyword[] keywords = gson.fromJson(json, Keyword[].class);
        if (keywords != null) {
            for (Keyword keyword : keywords) {
                // 这个id要全小写
                BaseMod.addKeyword("explain", keyword.NAMES[0], keyword.NAMES, keyword.DESCRIPTION);
            }
        }
    }

}