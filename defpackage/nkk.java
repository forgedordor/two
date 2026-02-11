package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nkk implements nlu {
    final /* synthetic */ nkw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nkk(nkw nkwVar) {
        this.a = nkwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlu
    public final void a(nlw nlwVar) {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            ((nkr) it.next()).y(mcw.a(nlwVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlu
    public final void b() {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            ((nkr) it.next()).z();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlu
    public final void d() {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            ((nkr) it.next()).B();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlu
    public final void e(mde mdeVar) {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            ((nkr) it.next()).C(mdeVar);
        }
    }

    @Override // defpackage.nlu
    public final /* synthetic */ void c() {
    }
}
