package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nex {
    public final int a;
    public final nen b;
    public final CopyOnWriteArrayList c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nex(CopyOnWriteArrayList copyOnWriteArrayList, nen nenVar) {
        this.c = copyOnWriteArrayList;
        this.a = 0;
        this.b = nenVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(final meo meoVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            C0186new c0186new = (C0186new) it.next();
            final ney neyVar = c0186new.b;
            mgb.an(c0186new.a, new Runnable() { // from class: nev
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    meoVar.a(neyVar);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final nej nejVar) {
        a(new meo() { // from class: neq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.meo
            public final void a(Object obj) {
                ((ney) obj).eB(0, this.a.b, nejVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final nee neeVar, final nej nejVar) {
        a(new meo() { // from class: neu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.meo
            public final void a(Object obj) {
                ((ney) obj).eC(0, this.a.b, neeVar, nejVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final nee neeVar, final nej nejVar) {
        a(new meo() { // from class: nes
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.meo
            public final void a(Object obj) {
                ((ney) obj).eD(0, this.a.b, neeVar, nejVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(final nee neeVar, final nej nejVar, final IOException iOException, final boolean z) {
        a(new meo() { // from class: net
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.meo
            public final void a(Object obj) {
                ((ney) obj).eE(0, this.a.b, neeVar, nejVar, iOException, z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(final nee neeVar, final nej nejVar, final int i) {
        a(new meo() { // from class: ner
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.meo
            public final void a(Object obj) {
                ((ney) obj).eF(0, this.a.b, neeVar, nejVar, i);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final nex g(nen nenVar) {
        return new nex(this.c, nenVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nex() {
        this(new CopyOnWriteArrayList(), null);
    }
}
