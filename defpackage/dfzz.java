package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfzz implements fcsu<dfzy> {
    public dfzy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/lang/Object; */
    @Override // defpackage.fcsu
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final dfzy b() {
        dfzy dfzyVar = this.a;
        if (dfzyVar != null) {
            return dfzyVar;
        }
        throw new IllegalStateException("Registration context not initialized!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.a = null;
    }
}
