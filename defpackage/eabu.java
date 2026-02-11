package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
class eabu extends eabz {
    private volatile double d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eabu(String str, eadc eadcVar) {
        super("com.google.android.libraries.user.profile.photopicker", str, eadcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eabc
    protected final /* synthetic */ Object a(Object obj) {
        return (Double) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eabc
    protected final /* bridge */ /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eabm
    public final /* bridge */ /* synthetic */ Object h() {
        return Double.valueOf(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eabm
    public final /* bridge */ /* synthetic */ void i(Object obj) {
        this.d = ((Double) obj).doubleValue();
    }
}
