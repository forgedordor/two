package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eoow extends eoou {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoou
    public final int a(eoox eooxVar) {
        int i;
        synchronized (eooxVar) {
            i = eooxVar.remainingField - 1;
            eooxVar.remainingField = i;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eoou
    public final void b(eoox eooxVar, Set set) {
        synchronized (eooxVar) {
            if (eooxVar.seenExceptionsField == null) {
                eooxVar.seenExceptionsField = set;
            }
        }
    }
}
