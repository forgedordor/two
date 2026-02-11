package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxep {
    public final dxeo a;
    public final int b;
    public final String c;
    public final String d = null;
    public final Throwable e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxep(dxeo dxeoVar, int i, String str, String str2, Throwable th) {
        this.a = dxeoVar;
        this.b = i;
        this.c = str;
        this.e = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dxep a(dxeo dxeoVar, Throwable th) {
        return new dxep(dxeoVar, -1, th.getMessage(), null, th);
    }
}
