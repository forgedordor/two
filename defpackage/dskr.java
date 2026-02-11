package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dskr implements eora {
    final /* synthetic */ dsks a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dskr(dsks dsksVar) {
        this.a = dsksVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Map map = (Map) obj;
        dsks dsksVar = this.a;
        synchronized (dsksVar) {
            if (!dsksVar.b) {
                dsksVar.a = new HashMap(map);
            }
            dsksVar.d = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        dsks dsksVar = this.a;
        synchronized (dsksVar) {
            dsksVar.d = null;
        }
    }
}
