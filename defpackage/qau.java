package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qau extends qbt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qau(Class cls) {
        super(cls);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qbt
    public final /* bridge */ /* synthetic */ qbu a() {
        if (this.a && this.c.l.d) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        return new qav(this);
    }
}
