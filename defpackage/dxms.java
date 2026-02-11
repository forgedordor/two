package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxms {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r0v6, r2v6 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(dxhe dxheVar, int i) {
        String string;
        if (dxheVar == null) {
            string = "no_account";
        } else {
            if (fbct.a.get().c()) {
                string = String.valueOf(dxheVar.e());
            } else {
                Class<?> cls = dxheVar.s().getClass();
                int i2 = fdcj.a;
                int iHashCode = new fdbi(cls).hashCode();
                int iHashCode2 = dxheVar.s().a().hashCode();
                StringBuilder sb = new StringBuilder();
                sb.append(iHashCode);
                sb.append(iHashCode2);
                string = sb.toString();
            }
            if (string == null) {
            }
        }
        return a.B(i, string, "GNP_SDK_JOB::", "::");
    }
}
