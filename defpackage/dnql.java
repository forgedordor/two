package defpackage;

import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.compose.emoji.ui.views.SingleEmojiViewWithVariantIndicator;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnql extends dnqo {
    public static final /* synthetic */ int y = 0;
    public final View s;
    public final SingleEmojiViewWithVariantIndicator t;
    public fdlr u;
    public dnmj v;
    public dnkf w;
    final /* synthetic */ dnqr x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnql(dnqr dnqrVar, View view) {
        super(view);
        this.x = dnqrVar;
        this.s = view;
        View viewB = ley.b(view, R.id.emoji);
        viewB.getClass();
        this.t = (SingleEmojiViewWithVariantIndicator) viewB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    @Override // defpackage.dnqo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(dnqu dnquVar) {
        Integer num;
        dnquVar.getClass();
        fdlr fdlrVar = this.u;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        SingleEmojiViewWithVariantIndicator singleEmojiViewWithVariantIndicator = this.t;
        dnqr dnqrVar = this.x;
        if (singleEmojiViewWithVariantIndicator.getWidth() != dnqrVar.j || singleEmojiViewWithVariantIndicator.getHeight() != dnqrVar.j) {
            int i = dnqrVar.j;
            singleEmojiViewWithVariantIndicator.setLayoutParams(new FrameLayout.LayoutParams(i, i));
            int i2 = dnqrVar.k;
            singleEmojiViewWithVariantIndicator.setPadding(i2, i2, i2, i2);
        }
        dnqs dnqsVar = (dnqs) dnquVar;
        dnmj dnmjVar = dnqsVar.a;
        this.v = dnmjVar;
        if (dnmjVar == null) {
            fdbq.c("emojiSet");
            dnmjVar = null;
        }
        if (fdbq.f(dnmjVar.a(), dnqrVar.F().d)) {
            num = dnqrVar.F().e;
            if (num != null) {
            }
        } else {
            Set setI = dnmjVar.i();
            if (!(setI instanceof Collection) || !setI.isEmpty()) {
                Iterator it = setI.iterator();
                while (it.hasNext()) {
                    CharSequence charSequenceA = ((dnke) it.next()).a();
                    dnkf dnkfVar = dnqrVar.F().d;
                    if (fdbq.f(charSequenceA, dnkfVar != null ? ((dnjr) dnkfVar).a : null)) {
                        num = dnqrVar.F().e;
                        if (num != null) {
                            singleEmojiViewWithVariantIndicator.setBackgroundResource(num.intValue());
                        }
                    }
                }
            }
            TypedValue typedValue = new TypedValue();
            if (singleEmojiViewWithVariantIndicator.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackgroundBorderless, typedValue, true)) {
                singleEmojiViewWithVariantIndicator.setBackgroundResource(typedValue.resourceId);
            }
        }
        singleEmojiViewWithVariantIndicator.f(SingleEmojiViewWithVariantIndicator.j);
        this.u = fdil.d(dnqrVar.e, null, null, new dnqj(this, dnqrVar, dnqsVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D() {
        dnkf dnkfVar = this.w;
        dnmj dnmjVar = null;
        if (dnkfVar == null) {
            fdbq.c("emoji");
            dnkfVar = null;
        }
        dnmj dnmjVar2 = this.v;
        if (dnmjVar2 == null) {
            fdbq.c("emojiSet");
        } else {
            dnmjVar = dnmjVar2;
        }
        SingleEmojiViewWithVariantIndicator singleEmojiViewWithVariantIndicator = this.t;
        singleEmojiViewWithVariantIndicator.f(new dnug(dnkfVar, dnmjVar));
        final dnqr dnqrVar = this.x;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: dnqh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dnql dnqlVar = this;
                dnmj dnmjVar3 = dnqlVar.v;
                if (dnmjVar3 == null) {
                    fdbq.c("emojiSet");
                    dnmjVar3 = null;
                }
                dnqrVar.l.a(dnqlVar, dnmjVar3);
            }
        };
        dngc dngcVar = dnqrVar.d;
        singleEmojiViewWithVariantIndicator.setOnClickListener(dngcVar.a("EmojiAdapter.EmojiViewHolder#onClick", onClickListener));
        singleEmojiViewWithVariantIndicator.setOnLongClickListener(dngcVar.b("EmojiAdapter.EmojiViewHolder#onLongClick", new View.OnLongClickListener() { // from class: dnqi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                dnql dnqlVar = this;
                dnmj dnmjVar3 = dnqlVar.v;
                if (dnmjVar3 == null) {
                    fdbq.c("emojiSet");
                    dnmjVar3 = null;
                }
                ((Boolean) dnqrVar.m.a(dnqlVar, dnmjVar3)).booleanValue();
                return true;
            }
        }));
    }
}
