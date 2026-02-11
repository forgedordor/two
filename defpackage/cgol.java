package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgol implements cgiq {
    final /* synthetic */ Context a;
    final /* synthetic */ fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgol(Context context, fcsu fcsuVar) {
        this.a = context;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiq
    public final eiju a(cldb cldbVar, Intent intent, Bundle bundle, cgkd cgkdVar) {
        return cgoj.a(this.a, cldbVar, bundle, intent, this.b);
    }
}
