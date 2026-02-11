package defpackage;

import java.util.Iterator;
import java.util.Set;
import org.chromium.net.RequestFinishedInfo;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esqc implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static esqd a(Object obj, Set set) {
        esqd esqdVarA = ((esqe) obj).a(true);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            esqdVarA.a.addRequestFinishedListener((RequestFinishedInfo.Listener) it.next());
        }
        esqdVarA.getClass();
        return esqdVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
