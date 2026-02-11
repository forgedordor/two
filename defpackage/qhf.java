package defpackage;

import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qhf extends qgy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qhf(qhp qhpVar) {
        super(qhpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qhb
    public final boolean b(qjn qjnVar) {
        int i = qjnVar.l.j;
        if (i != 3) {
            return Build.VERSION.SDK_INT >= 30 && i == 6;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qgy
    protected final int d() {
        return 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qgy
    public final /* bridge */ /* synthetic */ boolean e(Object obj) {
        qgj qgjVar = (qgj) obj;
        qgjVar.getClass();
        return !qgjVar.a || qgjVar.c;
    }
}
