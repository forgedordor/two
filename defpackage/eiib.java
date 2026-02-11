package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiib implements eora {
    final /* synthetic */ eifn a;
    final /* synthetic */ eora b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiib(eifn eifnVar, eora eoraVar) {
        this.a = eifnVar;
        this.b = eoraVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            this.b.b(obj);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        th.getClass();
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            this.b.hi(th);
        } finally {
        }
    }
}
