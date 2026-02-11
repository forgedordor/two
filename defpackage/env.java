package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class env implements Comparator {
    final /* synthetic */ eqr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public env(eqr eqrVar) {
        this.a = eqrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object objH = ((eou) obj).h();
        eqr eqrVar = this.a;
        return fcxl.a(Integer.valueOf(eqrVar.a(objH)), Integer.valueOf(eqrVar.a(((eou) obj2).h())));
    }
}
