package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acqo implements wd {
    final /* synthetic */ acrt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acqo(acrt acrtVar) {
        this.a = acrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wd
    public final void c(View view) {
        acrt.b(this.a.b).setImportantForAccessibility(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wd
    public final void d(View view) {
        acom acomVar = this.a.b;
        if (acrt.b(acomVar).getChildCount() == 0) {
            acrt.b(acomVar).setImportantForAccessibility(2);
        }
    }
}
