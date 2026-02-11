package defpackage;

import androidx.work.impl.WorkDatabase;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qma implements qab {
    final qhx a;
    final qjo b;
    public final qmg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        qas.d("WMFgUpdater");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qma(WorkDatabase workDatabase, qhx qhxVar, qmg qmgVar) {
        this.a = qhxVar;
        this.c = qmgVar;
        this.b = workDatabase.D();
    }
}
