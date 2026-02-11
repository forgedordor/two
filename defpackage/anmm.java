package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anmm implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgp a(Set set, Map map) {
        ekgp ekgpVarJ = ekgp.j(map);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ekgpVarJ = ((anml) it.next()).a(ekgpVarJ);
        }
        ekgpVarJ.getClass();
        return ekgpVarJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
