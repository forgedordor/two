package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dult {
    private final ejxr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dult(final dtpi dtpiVar) {
        this.a = ejxx.a(new ejxr() { // from class: duls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                dtqh dtqhVarY = dtpiVar.y();
                return dtqhVarY == dtqh.UNDEFINED ? dtqh.SHARED_PREFERENCES_ONLY : dtqhVarY;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dtqh a() {
        return (dtqh) this.a.get();
    }
}
