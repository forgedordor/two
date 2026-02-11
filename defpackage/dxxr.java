package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxxr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final dxxp a(Object obj, dxxk dxxkVar) {
        boolean z;
        String strC = dxxkVar.c(obj);
        boolean zG = dxxkVar.g(obj);
        strC.getClass();
        if (zG) {
            ekqi ekqiVar = new ekqi(strC);
            if (ekqiVar.c) {
                String str = ekqiVar.a;
                z = false;
                if ((str == null || !fdgn.t(str, "/seed/")) && !fdgn.j(ekqiVar.b, "glimitedaccount.com", false)) {
                }
            } else {
                z = true;
            }
        }
        return new dxxq(!z);
    }
}
