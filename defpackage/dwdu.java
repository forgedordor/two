package defpackage;

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwdu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static UUID a(evqs evqsVar) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(evqsVar.I());
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }
}
