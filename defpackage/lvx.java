package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public class lvx extends lvy {
    private final aku a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lvx() {
        this.a = new aku();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected void h() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lvw) ((akq) ((aks) it).next()).b).b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected void i() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lvw) ((akq) ((aks) it).next()).b).c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(lvv lvvVar, lvz lvzVar) {
        if (lvvVar == null) {
            throw new NullPointerException("source cannot be null");
        }
        lvw lvwVar = new lvw(lvvVar, lvzVar);
        lvw lvwVar2 = (lvw) this.a.f(lvvVar, lvwVar);
        if (lvwVar2 != null && lvwVar2.b != lvzVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (lvwVar2 == null && n()) {
            lvwVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(lvv lvvVar) {
        lvw lvwVar = (lvw) this.a.b(lvvVar);
        if (lvwVar != null) {
            lvwVar.c();
        }
    }

    public lvx(Object obj) {
        super(obj);
        this.a = new aku();
    }
}
