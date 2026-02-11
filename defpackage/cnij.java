package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnij {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fbrg a(String str) {
        if (str == null) {
            return null;
        }
        fbrg fbrgVar = new fbrg();
        fbqx fbqxVar = fbrg.c;
        int i = fbrb.d;
        fbrgVar.h(new fbqw("Authorization", fbqxVar), "Bearer ".concat(str));
        return fbrgVar;
    }
}
