package defpackage;

import j$.util.Map;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class cqhc implements Consumer {
    public final /* synthetic */ cqhd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [cqgx.apply(java.lang.Object):java.lang.Object, cqha.apply(java.lang.Object):java.lang.Object] */
    public /* synthetic */ cqhc(cqhd cqhdVar) {
        this.a = cqhdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void z(Object obj) {
        Integer num = (Integer) obj;
        num.intValue();
        cqhd cqhdVar = this.a;
        synchronized (cqhdVar.j) {
            Map map = cqhdVar.i;
            for (cqew cqewVar : (List) Map.EL.getOrDefault(map, num, new ArrayList())) {
                cqewVar.getClass();
                auvh.h(eijx.f(new cqhb(cqewVar), cqhdVar.b));
            }
            for (cqew cqewVar2 : (List) Map.EL.getOrDefault(map, -1, new ArrayList())) {
                cqewVar2.getClass();
                auvh.h(eijx.f(new cqhb(cqewVar2), cqhdVar.b));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
