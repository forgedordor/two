package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aufe extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aufe() {
        super(aufh.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        aufh aufhVar = (aufh) this.instance;
        evsy evsyVar = aufh.a;
        aufhVar.b();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            aufhVar.q.h(((aufg) it.next()).e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(aubs aubsVar) {
        copyOnWrite();
        aufh aufhVar = (aufh) this.instance;
        aubt aubtVar = (aubt) aubsVar.build();
        evsy evsyVar = aufh.a;
        aubtVar.getClass();
        aufhVar.a();
        aufhVar.m.add(aubtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(aubt aubtVar) {
        copyOnWrite();
        aufh aufhVar = (aufh) this.instance;
        evsy evsyVar = aufh.a;
        aubtVar.getClass();
        aufhVar.a();
        aufhVar.m.add(aubtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(aufg aufgVar) {
        copyOnWrite();
        aufh aufhVar = (aufh) this.instance;
        evsy evsyVar = aufh.a;
        aufgVar.getClass();
        aufhVar.b();
        aufhVar.q.h(aufgVar.e);
    }
}
