package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hia extends icr implements jfy {
    public fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hia(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final /* synthetic */ boolean dP() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final void dQ(final jto jtoVar) {
        jgh.c(this, hjo.a, new fdap() { // from class: hhy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                jgg jggVar = (jgg) obj;
                jggVar.getClass();
                hjn hjnVar = (hjn) jggVar;
                hjnVar.b = true;
                hjnVar.a.invoke(jtoVar);
                jfz.a(hjnVar);
                return false;
            }
        });
        this.a.invoke(jtoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        jgh.c(this, hjo.a, new fdap() { // from class: hhz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                jgg jggVar = (jgg) obj;
                jggVar.getClass();
                hjn hjnVar = (hjn) jggVar;
                hjnVar.b = false;
                jfz.a(hjnVar);
                return false;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final /* synthetic */ boolean u() {
        return false;
    }
}
