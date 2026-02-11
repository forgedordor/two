package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes.dex */
public final class owk {
    public static final owk a;
    public static final owk b;
    private static final /* synthetic */ owk[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        owk owkVar = new owk("LAUNCH_INITIAL_REFRESH", 0);
        a = owkVar;
        owk owkVar2 = new owk("SKIP_INITIAL_REFRESH", 1);
        b = owkVar2;
        owk[] owkVarArr = {owkVar, owkVar2};
        c = owkVarArr;
        fczb.a(owkVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private owk(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static owk[] values() {
        return (owk[]) c.clone();
    }
}
