package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsxc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(dsvd dsvdVar, List list) {
        boolean z;
        while (dsvdVar != null) {
            dsvd dsvdVar2 = dsvdVar;
            dsvq dsvqVarA = dsvdVar2.a();
            if (dsvqVarA != null) {
                eohx eohxVar = dsvqVarA.d;
                if (eohxVar == null) {
                    eohxVar = eohx.a;
                }
                ejwl.m((eohxVar.b & 8) != 0, "Instrumented view has no VE ID.");
                list.add(dsvqVarA);
            }
            Object objD = dsvdVar2.f.d();
            if (objD == 0) {
                if (!dsvdVar2.f.p()) {
                    evsl evslVarCheckIsLite = evsn.checkIsLite(dtaf.a);
                    dsvqVarA.d(evslVarCheckIsLite);
                    z = dsvqVarA.r.o(evslVarCheckIsLite.d);
                }
                ejwl.p(z, "Activity's content root (android.R.id.content) must be annotated with a VE. CVE root was: %s", dsvdVar);
                return;
            }
            dsvdVar = objD;
        }
    }
}
