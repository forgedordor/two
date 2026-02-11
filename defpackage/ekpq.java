package defpackage;

import java.util.Collection;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekpq extends ekep {
    final /* synthetic */ Map.Entry a;
    final /* synthetic */ ekpr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekpq(ekpr ekprVar, Map.Entry entry) {
        this.a = entry;
        this.b = ekprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep
    protected final Map.Entry b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep, java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return ekqd.a((Collection) this.a.getValue(), this.b.a.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep, defpackage.eker
    protected final /* synthetic */ Object hp() {
        return this.a;
    }
}
