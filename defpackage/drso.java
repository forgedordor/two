package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drso {
    private static volatile drso b;
    static final ekgb a = ekgb.w("⚕️", "♀️", "♂️", "♟️", "♾️", "⚧️");
    private static final ThreadLocal c = new drsn();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private drso() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static drso a() {
        drso drsoVar;
        drso drsoVar2 = b;
        if (drsoVar2 != null) {
            return drsoVar2;
        }
        synchronized (drso.class) {
            drsoVar = b;
            if (drsoVar == null) {
                drsoVar = new drso();
                b = drsoVar;
            }
        }
        return drsoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(String str) {
        return ((drsm) c.get()).a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean c(String str, drsj drsjVar) {
        short s;
        if (!drsjVar.a()) {
            if (!b(str)) {
                if (a.contains(str)) {
                    str = str.replace("️", "");
                    if (!b(str)) {
                        str = null;
                    }
                }
            }
            if (str == null) {
                return false;
            }
            return b(str);
        }
        if (!drsjVar.a()) {
            return b(str);
        }
        drsm drsmVar = (drsm) c.get();
        lok lokVarA = drsl.instance.a();
        if (lokVarA == null) {
            return drsmVar.a(str);
        }
        Integer num = drsjVar.c;
        if (num == null) {
            ((ekrd) drsl.a.a(drub.a).h("com/google/android/libraries/inputmethod/emoji/renderer/EmojiCompatManager$CompatMetaData", "getMetaVersion", 138, "EmojiCompatManager.java")).q("meta version is not set but getMetaVersion() is called.");
            s = -2147483648;
        } else {
            num.intValue();
            s = 2147483647;
        }
        lcg.d(lokVarA.g(), "Not initialized yet");
        lcg.j(str, "sequence cannot be null");
        lol lolVarA = lokVarA.e.a.a(str);
        if (lolVarA != null) {
            plh plhVarD = lolVarA.d();
            int iB = plhVarD.b(10);
            if ((iB != 0 ? plhVarD.b.getShort(iB + plhVarD.a) : (short) 0) <= s) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ekgb d(ekgb ekgbVar, drsj drsjVar) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        int size = ekgbVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) ekgbVar.get(i2);
            if (c(str, drsjVar)) {
                ekfwVar.h(str);
            }
        }
        return ekfwVar.g();
    }
}
