package defpackage;

import android.content.Context;
import com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahov implements eyik {
    private final ahkn a;
    private final ahow b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahov(ahkn ahknVar, ahow ahowVar) {
        this.a = ahknVar;
        this.b = ahowVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final Object b() {
        ahkn ahknVar = this.a;
        return new PeriodicWorker((Context) ahknVar.t.b(), this.b.a, (dtsl) ahknVar.a.Br.b(), (eosc) ahknVar.aJ.b());
    }
}
