package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dyvo implements rlr {
    private final Context a;
    private final dyyv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyvo(Context context, dyyv dyyvVar) {
        this.a = context;
        this.b = dyyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlr
    public final rlq b(rlz rlzVar) {
        return new dyvy(this.a, this.b);
    }
}
