package defpackage;

import android.content.Intent;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehed implements ehti, ehsz {
    private final ehej a;
    private final Set b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehed(Map map, ehej ehejVar, eosd eosdVar) {
        map.getClass();
        ehejVar.getClass();
        eosdVar.getClass();
        this.a = ehejVar;
        this.b = map.keySet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ehti
    public final ListenableFuture a(Intent intent) throws IOException {
        intent.getClass();
        String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
        eieu eieuVarJ = eiiy.j("Updating experiments", eiey.a);
        try {
            ListenableFuture listenableFutureG = stringExtra == null ? this.a.g() : this.b.contains(stringExtra) ? this.a.f(stringExtra) : eork.i(null);
            egoc.c(listenableFutureG, "Failed updating experiments for package %s", stringExtra);
            final fdap fdapVar = new fdap() { // from class: eheb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((Exception) obj).getClass();
                    return null;
                }
            };
            ListenableFuture listenableFutureE = eika.e(listenableFutureG, Exception.class, new ejvr() { // from class: ehec
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    fdapVar.invoke(obj);
                    return null;
                }
            }, eoqg.a);
            fczl.a(eieuVarJ, null);
            return listenableFutureE;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsz
    public final long b() {
        return 25000L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsz
    public final long c() {
        return 25000L;
    }
}
