package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwum extends dwvi {
    private ekgb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvi
    public final dwvl a() {
        ekgb ekgbVar = this.a;
        if (ekgbVar != null) {
            return new dwun(ekgbVar);
        }
        throw new IllegalStateException("Missing required properties: verticalLayoutButtons");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwvi
    public final void b(ekgb ekgbVar) {
        if (ekgbVar == null) {
            throw new NullPointerException("Null verticalLayoutButtons");
        }
        this.a = ekgbVar;
    }
}
