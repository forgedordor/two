package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class elkh extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elkh() {
        super(elki.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        elki elkiVar = (elki) this.instance;
        elki elkiVar2 = elki.a;
        evsx evsxVar = elkiVar.E;
        if (!evsxVar.c()) {
            elkiVar.E = evsn.mutableCopy(evsxVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            elkiVar.E.h(((elns) it.next()).C);
        }
    }
}
