package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eolt extends ekep {
    final /* synthetic */ Map.Entry a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eolt(Map.Entry entry) {
        this.a = entry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep
    protected final Map.Entry b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep, java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return new eoma((List) this.a.getValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekep, defpackage.eker
    protected final /* synthetic */ Object hp() {
        return this.a;
    }
}
