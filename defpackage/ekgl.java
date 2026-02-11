package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekgl extends ekbn {
    final /* synthetic */ Map.Entry a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekgl(Map.Entry entry) {
        this.a = entry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbn, java.util.Map.Entry
    public final Object getKey() {
        return this.a.getKey();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekbn, java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return new ekph(this.a.getValue());
    }
}
