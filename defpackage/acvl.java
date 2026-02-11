package defpackage;

import android.content.ActivityNotFoundException;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acvl extends ClickableSpan {
    final /* synthetic */ acvm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acvl(acvm acvmVar) {
        this.a = acvmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        try {
            acvm acvmVar = this.a;
            ((achu) acvmVar.c.b()).g(acvmVar.b.G());
        } catch (ActivityNotFoundException e) {
            eksl ekslVar = (eksl) acvm.a.j();
            ekslVar.X(cqnc.S, "GroupUpgradeBottomSheetFragmentPeer");
            ((eksl) ekslVar.g(e)).q("RCS Learn More Activity was not found.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
