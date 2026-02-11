package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes.dex */
public final class gvc {
    public static final gvc a;
    public static final gvc b;
    private static final /* synthetic */ gvc[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        gvc gvcVar = new gvc("Dismissed", 0);
        a = gvcVar;
        gvc gvcVar2 = new gvc("ActionPerformed", 1);
        b = gvcVar2;
        gvc[] gvcVarArr = {gvcVar, gvcVar2};
        c = gvcVarArr;
        fczb.a(gvcVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private gvc(String str, int i) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static gvc[] values() {
        return (gvc[]) c.clone();
    }
}
