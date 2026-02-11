package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class cqsv implements Supplier {
    public final /* synthetic */ emke a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [cqsx.b(android.net.Uri, int, int, long):byte[], cqsx.i(int, int, android.net.Uri, long, long):void] */
    public /* synthetic */ cqsv(emke emkeVar) {
        this.a = emkeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        return (emki) this.a.build();
    }
}
