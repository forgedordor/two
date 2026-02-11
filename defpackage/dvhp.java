package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvhp {
    public static dvhp a;
    private final Map b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvhp(Map map) {
        this.b = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dvhp a() {
        dvhp dvhpVar = a;
        if (dvhpVar != null) {
            return dvhpVar;
        }
        dvhv.c("IntentHelper", "No instance available, call initialize first.");
        throw new IllegalArgumentException("No instance available, please call initialize first.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(int i) {
        return (String) this.b.get(Integer.valueOf(i));
    }
}
