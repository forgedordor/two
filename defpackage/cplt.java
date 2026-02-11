package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cplt extends cpth {
    private ekgi a;
    private ekgp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpth
    public final cpti a() {
        ekgp ekgpVarC;
        ekgi ekgiVar = this.a;
        if (ekgiVar == null) {
            if (this.b == null) {
                ekgpVarC = ekoj.a;
            }
            return new cplu(this.b);
        }
        ekgpVarC = ekgiVar.c();
        this.b = ekgpVarC;
        return new cplu(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpth
    public final ekgi b() {
        if (this.a == null) {
            this.a = new ekgi();
        }
        return this.a;
    }
}
