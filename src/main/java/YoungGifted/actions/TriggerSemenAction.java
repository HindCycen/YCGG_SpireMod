package YoungGifted.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class TriggerSemenAction extends AbstractGameAction {
    AbstractCard card;

    public TriggerSemenAction(AbstractCard callingCard) {
        this.card = callingCard;
    }

    @Override
    public void update() {

        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {

            for (AbstractPower p : mo.powers) {
                p.triggerMarks(this.card);
            }
        }

        this.isDone = true;
    }
}
