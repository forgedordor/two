package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvdf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final bvdg a(String str) {
        if (str == null) {
            return new bvdg(-1);
        }
        Integer numG = fdgn.g(str);
        return numG != null ? new bvdg(numG.intValue()) : new bvdg(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String b(bvdg bvdgVar) {
        bvdgVar.getClass();
        String str = bvdgVar.a;
        return str == null ? String.valueOf(bvdgVar.b) : str;
    }
}
