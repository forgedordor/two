package defpackage;

import android.hardware.Sensor;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abba implements eora {
    final /* synthetic */ abbc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abba(abbc abbcVar) {
        this.a = abbcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        abbc abbcVar = this.a;
        Sensor sensor = abbcVar.g;
        if (sensor != null) {
            abbcVar.h.registerListener(abbcVar, sensor, 2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        abbc.a.r("Fail to get phenotype flag config");
    }
}
