package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dovg {
    public static final dovg a;
    public static final dovg b;
    private static final /* synthetic */ dovg[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dovg dovgVar = new dovg("NONE", 0);
        a = dovgVar;
        dovg dovgVar2 = new dovg("CLEAR", 1);
        b = dovgVar2;
        dovg[] dovgVarArr = {dovgVar, dovgVar2};
        c = dovgVarArr;
        fczb.a(dovgVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dovg(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dovg[] values() {
        return (dovg[]) c.clone();
    }
}
