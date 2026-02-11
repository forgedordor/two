package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbfi implements fbfh {
    public static final dzzh a;
    public static final dzzh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzzf dzzfVarB = new dzzf(dzyc.a("com.google.lighter.android")).a().b();
        a = dzzfVarB.n("tachyon_host_name", "instantmessaging-pa.googleapis.com");
        b = dzzfVarB.m("tachyon_port_number", 443L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbfh
    public final long a() {
        return ((Long) b.b()).longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbfh
    public final String b() {
        return (String) a.b();
    }
}
