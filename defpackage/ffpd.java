package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffpd {
    public static final ffpd a = new ffpd("hqc-128", 384);
    public static final ffpd b = new ffpd("hqc-192", 640);
    public static final ffpd c = new ffpd("hqc-256", 640);
    public final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ffpd(String str, int i) {
        this.d = str;
        Math.ceil(i >> 7);
    }
}
