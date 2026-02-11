package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cid implements bpu {
    final /* synthetic */ List a;
    final /* synthetic */ azd b;
    final /* synthetic */ cif c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cid(cif cifVar, List list, azd azdVar) {
        this.c = cifVar;
        this.a = list;
        this.b = azdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v0, types: [azd, bir] */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        this.c.b = null;
        List list = this.a;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.b.u((bhr) it.next());
        }
        list.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.c.b = null;
    }
}
