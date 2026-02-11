package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehht implements ecer {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ecer
    public final /* bridge */ /* synthetic */ Object a(eceq eceqVar) throws IOException {
        InputStream inputStreamA = new echh().a(eceqVar);
        try {
            eaar eaarVarC = eaar.c(evqz.K(inputStreamA));
            fczl.a(inputStreamA, null);
            return eaarVarC;
        } finally {
        }
    }
}
