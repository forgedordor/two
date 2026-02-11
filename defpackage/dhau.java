package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhau {
    public final /* synthetic */ dhaw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhau(dhaw dhawVar) {
        this.a = dhawVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i, String str) {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((dhay) it.next()).a(i, str);
        }
    }
}
