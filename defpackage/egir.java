package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egir {
    private final egcd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egir(egcd egcdVar) {
        this.a = egcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture a(int i) {
        if (i == -1) {
            return eork.h(new egdj());
        }
        egcd egcdVar = this.a;
        final efwo efwoVarB = efwo.b(i);
        return eooq.f(egcdVar.h(efwoVarB), eiid.a(new ejvr() { // from class: egiq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    return efwoVarB;
                }
                throw new egdj("Stored account is disabled. Avoid this situation with an AccountDisabledInterceptor as described in go/tiktok-account/storage.md#storing-account-data-in-singleton-storage");
            }
        }), eoqg.a);
    }
}
