package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqsb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eqso a(eqsa eqsaVar) throws IOException {
        try {
            InputStream inputStream = eqsaVar.a;
            evrr evrrVar = evrr.a;
            evuq evuqVar = evuq.a;
            erml ermlVar = (erml) evsn.parseFrom(erml.a, inputStream, evrr.a);
            eqsaVar.a.close();
            return eqso.d(ermlVar);
        } catch (Throwable th) {
            eqsaVar.a.close();
            throw th;
        }
    }
}
