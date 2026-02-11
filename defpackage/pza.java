package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes.dex */
public final class pza {
    public static final pza a;
    public static final pza b;
    private static final /* synthetic */ pza[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        pza pzaVar = new pza("EXPONENTIAL", 0);
        a = pzaVar;
        pza pzaVar2 = new pza("LINEAR", 1);
        b = pzaVar2;
        pza[] pzaVarArr = {pzaVar, pzaVar2};
        c = pzaVarArr;
        fczb.a(pzaVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private pza(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static pza[] values() {
        return (pza[]) c.clone();
    }
}
