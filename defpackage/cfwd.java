package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfwd {
    public static final cfwd a;
    public static final cfwd b;
    private static final /* synthetic */ cfwd[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cfwd cfwdVar = new cfwd("AVAILABLE", 0);
        a = cfwdVar;
        cfwd cfwdVar2 = new cfwd("UNAVAILABLE", 1);
        b = cfwdVar2;
        cfwd[] cfwdVarArr = {cfwdVar, cfwdVar2};
        c = cfwdVarArr;
        fczb.a(cfwdVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private cfwd(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cfwd[] values() {
        return (cfwd[]) c.clone();
    }
}
