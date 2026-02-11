package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cvjb extends wv implements lvj {
    protected final lvc s;
    private List t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvjb(lvc lvcVar, View view) {
        super(view);
        this.s = lvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(Object obj) {
        cqaz.g();
        cqaz.g();
        if (this.t == null) {
            this.t = new ArrayList();
        }
        List list = this.t;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((lvv) it.next()).l(this);
        }
        list.clear();
        E(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void D(lvv lvvVar, lvz lvzVar) {
        cqaz.g();
        lvvVar.f(this, lvzVar);
        this.t.add(lvvVar);
    }

    protected abstract void E(Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvj
    public final lvc P() {
        return this.s;
    }
}
