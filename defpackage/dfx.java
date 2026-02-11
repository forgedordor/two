package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes.dex */
public final class dfx {
    public static final dfx a;
    public static final dfx b;
    public static final dfx c;
    private static final /* synthetic */ dfx[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dfx dfxVar = new dfx("Default", 0);
        a = dfxVar;
        dfx dfxVar2 = new dfx("UserInput", 1);
        b = dfxVar2;
        dfx dfxVar3 = new dfx("PreventUserInput", 2);
        c = dfxVar3;
        dfx[] dfxVarArr = {dfxVar, dfxVar2, dfxVar3};
        d = dfxVarArr;
        fczb.a(dfxVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfx(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfx[] values() {
        return (dfx[]) d.clone();
    }
}
