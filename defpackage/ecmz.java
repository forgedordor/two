package defpackage;

import java.io.File;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecmz implements eora {
    final /* synthetic */ ecng a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecmz(ecng ecngVar) {
        this.a = ecngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        new File(this.a.b.getDatabasePath((String) obj).getPath().concat(".bak")).delete();
    }

    @Override // defpackage.eora
    public final void hi(Throwable th) {
    }
}
