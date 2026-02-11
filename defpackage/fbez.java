package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbez implements fbey {
    public static final dzzh a;
    public static final dzzh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzzf dzzfVarB = new dzzf(dzyc.a("com.google.lighter.android")).a().b();
        a = dzzfVarB.o("enable_memory_recording", false);
        b = dzzfVarB.o("enable_timing", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbey
    public final boolean a() {
        return ((Boolean) a.b()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbey
    public final boolean b() {
        return ((Boolean) b.b()).booleanValue();
    }
}
