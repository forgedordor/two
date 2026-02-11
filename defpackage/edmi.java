package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edmi {
    exwf a;
    final Map b = DesugarCollections.synchronizedMap(new HashMap());
    final List c = DesugarCollections.synchronizedList(new ArrayList());
    final /* synthetic */ edmj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edmi(edmj edmjVar) {
        this.d = edmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb a() {
        return ekgb.n(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(exwf exwfVar, Throwable th) {
        this.c.add(((edhi) this.b.remove(exwfVar)).e(true != this.d.f.a() ? 15 : 3, th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(exwf exwfVar) {
        edhi edhiVarA = this.d.h.a(exwfVar);
        edhiVarA.d();
        this.b.put(exwfVar, edhiVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(exwf exwfVar) {
        this.c.add(((edhi) this.b.remove(exwfVar)).a());
    }
}
