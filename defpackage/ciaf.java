package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ciaf extends cici {
    public Optional a = Optional.empty();
    private boolean b;
    private byte c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cici
    public final cicj a() {
        if (this.c == 1) {
            return new ciag(this.a, this.b);
        }
        throw new IllegalStateException("Missing required properties: conversationExistsByThreadId");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cici
    public final void b(boolean z) {
        this.b = z;
        this.c = (byte) 1;
    }
}
