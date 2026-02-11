package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecna implements eora {
    final /* synthetic */ ecng a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecna(ecng ecngVar) {
        this.a = ecngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (new File(((SQLiteDatabase) obj).getPath()).exists()) {
            return;
        }
        ecng ecngVar = this.a;
        synchronized (ecngVar.j) {
            ecngVar.e();
        }
    }

    @Override // defpackage.eora
    public final void hi(Throwable th) {
    }
}
