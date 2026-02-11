package defpackage;

import java.security.Provider;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ervc implements ervf {
    private final ervo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ervc(ervo ervoVar) {
        this.a = ervoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ervf
    public final Object a(String str) {
        Iterator it = ervg.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
        while (it.hasNext()) {
            try {
                return this.a.a(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
        return this.a.a(str, null);
    }
}
