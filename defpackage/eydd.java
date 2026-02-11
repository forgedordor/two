package defpackage;

import java.security.MessageDigest;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eydd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        ejwi ejwiVarB = ejwi.i(null).b(new ejvr() { // from class: eydc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((MessageDigest) obj).getAlgorithm();
            }
        });
        if (ejwiVarB.g()) {
            if (ejuf.e((CharSequence) ejwiVarB.c(), "md5") || ejuf.e((CharSequence) ejwiVarB.c(), "sha-1")) {
                ejuf.e((CharSequence) ejwiVarB.c(), "md5");
                eldz eldzVar = eldz.e;
                throw null;
            }
        }
    }
}
