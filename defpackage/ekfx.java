package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekfx extends ekan {
    private final ekgb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekfx(ekgb ekgbVar, int i) {
        super(ekgbVar.size(), i);
        this.a = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekan
    protected final Object a(int i) {
        return this.a.get(i);
    }
}
