package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pmz extends pmy {
    final /* synthetic */ csq a;
    final /* synthetic */ pna b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pmz(pna pnaVar, csq csqVar) {
        this.b = pnaVar;
        this.a = csqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void b(pmx pmxVar) {
        ((ArrayList) this.a.get(this.b.b)).remove(pmxVar);
        pmxVar.I(this);
    }
}
