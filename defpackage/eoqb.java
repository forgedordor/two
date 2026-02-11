package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class eoqb extends eoot {
    private List b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eoqb(ekfn ekfnVar, boolean z) {
        super(ekfnVar, z, true);
        List listD = ekfnVar.isEmpty() ? Collections.EMPTY_LIST : ekjz.d(ekfnVar.size());
        for (int i = 0; i < ekfnVar.size(); i++) {
            listD.add(null);
        }
        this.b = listD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoot
    public final void e(int i, Object obj) {
        List list = this.b;
        if (list != null) {
            list.set(i, new eoqa(obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoot
    public final void g() {
        List list = this.b;
        if (list != null) {
            set(w(list));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoot
    public final void v(int i) {
        super.v(i);
        this.b = null;
    }

    public abstract Object w(List list);
}
