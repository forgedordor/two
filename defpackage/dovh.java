package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dovh {
    public static final dovh a;
    public static final dovh b;
    private static final /* synthetic */ dovh[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dovh dovhVar = new dovh("SEARCH", 0);
        a = dovhVar;
        dovh dovhVar2 = new dovh("BACK", 1);
        b = dovhVar2;
        dovh[] dovhVarArr = {dovhVar, dovhVar2};
        c = dovhVarArr;
        fczb.a(dovhVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dovh(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dovh[] values() {
        return (dovh[]) c.clone();
    }
}
