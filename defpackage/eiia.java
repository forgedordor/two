package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiia implements ejvr {
    final /* synthetic */ eifn a;
    final /* synthetic */ ejvr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiia(eifn eifnVar, ejvr ejvrVar) {
        this.a = eifnVar;
        this.b = ejvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ejvr
    public final Object apply(Object obj) {
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            return this.b.apply(obj);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
