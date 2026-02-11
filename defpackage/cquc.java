package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface cquc extends Closeable {
    public static final cquc d = new cquc() { // from class: cqua
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.cquc, java.io.Closeable, java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            cqub.a(this);
        }

        @Override // defpackage.cquc
        public final void a() {
        }
    };

    void a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();
}
