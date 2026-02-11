package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aff extends afl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aff(ajy ajyVar) {
        super(ajyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        String str = this.a.d;
        lcg.i(str);
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List b() {
        ajt ajtVar = this.a.f;
        return ajtVar == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(ajtVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        ajt ajtVar = this.a.f;
        if (ajtVar == null) {
            return false;
        }
        return ajtVar.a;
    }
}
