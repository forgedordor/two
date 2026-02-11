package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dymu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object a(dxxk dxxkVar, Object obj, ekgp ekgpVar, Object obj2) {
        if (obj == null || !dxxkVar.g(obj)) {
            return null;
        }
        Object obj3 = ekgpVar.get(b(dxxkVar, obj));
        return obj3 != null ? obj3 : obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(dxxk dxxkVar, Object obj) {
        return dxxkVar.c(obj);
    }
}
