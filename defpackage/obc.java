package defpackage;

import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes.dex */
final class obc {
    public long a;
    public final mdk b;
    public final mdp c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public obc(mdk mdkVar, mdp mdpVar, long j) {
        this.b = mdkVar;
        this.a = j;
        this.c = mdpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ByteBuffer byteBuffer, long j) {
        mee.a(j >= this.a);
        byteBuffer.position(byteBuffer.position() + (((int) (j - this.a)) * this.b.e));
        this.a = j;
    }
}
