package defpackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.function.Supplier;
import org.chromium.net.CronetEngine;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abde implements eycg {
    private final aghv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abde(aghv aghvVar) {
        this.a = aghvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eycg
    public final HttpURLConnection a(String str) {
        return (HttpURLConnection) ((CronetEngine) this.a.a().orElseThrow(new Supplier() { // from class: abdd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IOException("Unable to load cronet engine.");
            }
        })).openConnection(new URL(str));
    }
}
