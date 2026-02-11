package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekno extends eknw implements Serializable {
    public static final ekno a = new ekno();
    private static final long serialVersionUID = 0;
    private transient eknw b;
    private transient eknw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ekno() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Object readResolve() {
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eknw
    public final eknw a() {
        eknw eknwVar = this.b;
        if (eknwVar != null) {
            return eknwVar;
        }
        eknp eknpVar = new eknp(this);
        this.b = eknpVar;
        return eknpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eknw
    public final eknw b() {
        eknw eknwVar = this.c;
        if (eknwVar != null) {
            return eknwVar;
        }
        eknq eknqVar = new eknq(this);
        this.c = eknqVar;
        return eknqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eknw
    public final eknw c() {
        return ekop.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eknw, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Ordering.natural()";
    }
}
