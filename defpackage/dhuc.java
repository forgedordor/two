package defpackage;

import j$.util.Optional;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhuc implements dhub {
    private final Map a;
    private final Optional b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhuc(Map map, Optional optional) {
        this.a = map;
        this.b = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhub
    public final dhuh a(String str) {
        dhuy dhuyVar = (dhuy) this.a.get(str);
        if (dhuyVar == null) {
            dhuyVar = dhuy.a;
        }
        Object objB = fdct.b(this.b);
        if (true != dhuyVar.d) {
            objB = null;
        }
        return (dhuh) objB;
    }
}
