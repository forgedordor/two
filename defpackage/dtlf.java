package defpackage;

import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtlf implements Runnable {
    final /* synthetic */ dtlg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtlf(dtlg dtlgVar) {
        this.a = dtlgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        dtli dtliVar = this.a.a;
        if (dtliVar.getParent() instanceof ViewGroup) {
            ((ViewGroup) dtliVar.getParent()).removeView(dtliVar);
        }
    }
}
