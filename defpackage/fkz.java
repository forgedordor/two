package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fkz implements Comparator {
    final /* synthetic */ cuk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fkz(cuk cukVar) {
        this.a = cukVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        cuk cukVar = this.a;
        return fcxl.a(Integer.valueOf(cukVar.b(jLongValue)), Integer.valueOf(cukVar.b(((Number) obj2).longValue())));
    }
}
