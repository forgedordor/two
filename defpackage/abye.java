package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abye implements Runnable {
    private final eigp a;
    private final egzh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abye(eigp eigpVar, egzh egzhVar) {
        eigpVar.getClass();
        egzhVar.getClass();
        this.a = eigpVar;
        this.b = egzhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        eieh eiehVarA = this.a.a("auto_refresh_backup_sync_card");
        try {
            this.b.a(eijx.e(null), cpyk.a);
            fczl.a(eiehVarA, null);
        } finally {
        }
    }
}
