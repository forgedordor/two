package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djyi {
    public static final djyi a;
    public static final djyi b;
    public static final djyi c;
    private static final /* synthetic */ djyi[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        djyi djyiVar = new djyi("DEFAULT", 0);
        a = djyiVar;
        djyi djyiVar2 = new djyi("RICH", 1);
        b = djyiVar2;
        djyi djyiVar3 = new djyi("UNKNOWN", 2);
        c = djyiVar3;
        djyi[] djyiVarArr = {djyiVar, djyiVar2, djyiVar3};
        d = djyiVarArr;
        fczb.a(djyiVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private djyi(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static djyi[] values() {
        return (djyi[]) d.clone();
    }
}
