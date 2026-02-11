package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcej extends fbpc {
    private final Map a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcej(Map map) {
        this.a = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbpc
    public final fbsr a(String str) {
        return (fbsr) this.a.get(str);
    }
}
