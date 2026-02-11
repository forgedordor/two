package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes.dex */
public final class gsq {
    public static final gsq a;
    public static final gsq b;
    public static final gsq c;
    private static final /* synthetic */ gsq[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        gsq gsqVar = new gsq("Hidden", 0);
        a = gsqVar;
        gsq gsqVar2 = new gsq("Expanded", 1);
        b = gsqVar2;
        gsq gsqVar3 = new gsq("PartiallyExpanded", 2);
        c = gsqVar3;
        gsq[] gsqVarArr = {gsqVar, gsqVar2, gsqVar3};
        d = gsqVarArr;
        fczb.a(gsqVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private gsq(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static gsq[] values() {
        return (gsq[]) d.clone();
    }
}
