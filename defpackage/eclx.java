package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eclx implements ecjn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecjn
    public final /* bridge */ /* synthetic */ void a(Object obj, OutputStream outputStream) {
        ((evuh) obj).writeTo(outputStream);
    }

    public abstract evrr b();

    public abstract evuh c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r3v1, types: [evuh, java.lang.Object] */
    public final evuh d(InputStream inputStream) {
        return c().getParserForType().k(inputStream, b());
    }
}
