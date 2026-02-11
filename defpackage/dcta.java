package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class dcta implements ejxr {
    public final /* synthetic */ Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejxr
    public final Object get() {
        int i = dctb.a;
        return this.a.getSharedPreferences("DuoKitPrefs", 0);
    }
}
