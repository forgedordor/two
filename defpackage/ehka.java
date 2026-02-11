package defpackage;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehka implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ehey a(ehkg ehkgVar, ehez ehezVar, final efwo efwoVar, Map map, final egip egipVar, final eheg ehegVar, Executor executor, final egbf egbfVar, final ehhy ehhyVar) {
        ehkgVar.getClass();
        ehezVar.getClass();
        efwoVar.getClass();
        ehegVar.getClass();
        executor.getClass();
        egbfVar.getClass();
        return ehezVar.a(ehde.d, new fdap() { // from class: ehjv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                Uri uriA = egipVar.a(egip.a, "phenotype/".concat(str)).a();
                uriA.getClass();
                return uriA;
            }
        }, executor, map, ehjy.a, new ehjz(ehkgVar), new eooz() { // from class: ehjw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                String str = (String) obj;
                str.getClass();
                return ehegVar.b(str, efwoVar);
            }
        }, new fdae() { // from class: ehjx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return ehhyVar.a(((egdb) egbfVar.i(efwoVar)).a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
