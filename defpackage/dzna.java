package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzna implements ejxr {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzna(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejxr
    public final /* bridge */ /* synthetic */ Object get() {
        Context context = this.a;
        return dqyw.g(context) ? ejud.a : ejwi.j(new File(context.getFilesDir(), "primes/crash"));
    }
}
