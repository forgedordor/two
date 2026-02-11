package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rme implements rlr {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rme(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlr
    public final rlq b(rlz rlzVar) {
        return new rmg(this.a, rlzVar.a(Integer.class, AssetFileDescriptor.class));
    }
}
