package defpackage;

import android.util.Log;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class ecmo implements ecni {
    final /* synthetic */ ecmp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecmo(ecmp ecmpVar) {
        this.d = ecmpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecni
    public final void c() {
        Log.v("ASQLDB", ecoa.e(this.d.a.rawQuery("EXPLAIN QUERY PLAN ".concat(b()), null)));
    }
}
