package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nak {
    public final int a;
    public final nen b;
    public final CopyOnWriteArrayList c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nak(CopyOnWriteArrayList copyOnWriteArrayList, nen nenVar) {
        this.c = copyOnWriteArrayList;
        this.a = 0;
        this.b = nenVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            naj najVar = (naj) it.next();
            final nal nalVar = najVar.b;
            mgb.an(najVar.a, new Runnable() { // from class: nah
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    nalVar.eG(0, this.a.b);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            naj najVar = (naj) it.next();
            final nal nalVar = najVar.b;
            mgb.an(najVar.a, new Runnable() { // from class: naf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    nalVar.eH(0, this.a.b);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            naj najVar = (naj) it.next();
            final nal nalVar = najVar.b;
            mgb.an(najVar.a, new Runnable() { // from class: nag
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    nalVar.eI(0, this.a.b, i);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            naj najVar = (naj) it.next();
            final nal nalVar = najVar.b;
            mgb.an(najVar.a, new Runnable() { // from class: nae
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    nalVar.eJ(0, this.a.b, exc);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            naj najVar = (naj) it.next();
            final nal nalVar = najVar.b;
            mgb.an(najVar.a, new Runnable() { // from class: nai
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    nalVar.eK(0, this.a.b);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final nak f(nen nenVar) {
        return new nak(this.c, nenVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nak() {
        this(new CopyOnWriteArrayList(), null);
    }
}
