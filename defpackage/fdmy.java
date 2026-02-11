package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdmy extends fdze implements Runnable {
    public final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdmy(long j, fcxy fcxyVar) {
        super(fcxyVar.u(), fcxyVar);
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdic, defpackage.fdme
    public final String h() {
        return super.h() + "(timeMillis=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        String strA;
        fdkh fdkhVarE = fdkj.e(((fdic) this).a);
        fdkk fdkkVar = fdkhVarE instanceof fdkk ? (fdkk) fdkhVarE : null;
        long j = this.b;
        if (fdkkVar != null) {
            long j2 = fdhi.a;
            fdhk.g(j, fdhl.c);
            strA = fdkkVar.a();
            if (strA == null) {
                strA = a.A(j, "Timed out waiting for ", " ms");
            }
        }
        O(new fdmx(strA, this));
    }
}
