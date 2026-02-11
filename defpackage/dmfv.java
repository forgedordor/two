package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmfv implements fdap {
    final /* synthetic */ kpv a;
    final /* synthetic */ List b;
    final /* synthetic */ Map c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmfv(kpv kpvVar, List list, Map map) {
        this.a = kpvVar;
        this.b = list;
        this.c = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = this.b;
        Map map = this.c;
        this.a.c((iyk) obj, list, map);
        return fctx.a;
    }
}
