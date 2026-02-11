package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ptm implements ptj {
    final /* synthetic */ pto a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ptm(pto ptoVar) {
        this.a = ptoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ptj
    public final void a() {
        Iterator it = this.a.d.iterator();
        it.getClass();
        if (it.hasNext()) {
            throw null;
        }
    }
}
