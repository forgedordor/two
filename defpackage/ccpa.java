package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.SequenceInputStream;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final InputStream a(fdev fdevVar) {
        return new SequenceInputStream(new ccoz(new fdft((fdfu) fdey.j(fdevVar, new fdap() { // from class: ccoy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                return new ByteArrayInputStream(bArr);
            }
        }))));
    }
}
