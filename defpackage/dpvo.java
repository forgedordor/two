package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpvo implements dpvv {
    final /* synthetic */ dpvp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpvo(dpvp dpvpVar) {
        this.a = dpvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvv
    public final void a(int i, float f) {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((dpvv) it.next()).a(i, f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvv
    public final void b(int i) {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((dpvv) it.next()).b(i);
        }
    }
}
