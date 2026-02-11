package defpackage;

import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqob implements eora {
    private final ejvr a;
    private final ejvr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqob(final Consumer consumer) {
        this.a = eiid.a(new ejvr() { // from class: cqoa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                consumer.accept(obj);
                return null;
            }
        });
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        ejvr ejvrVar = this.b;
        if (ejvrVar != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cqob(final Consumer consumer, final Consumer consumer2) {
        this.a = eiid.a(new ejvr() { // from class: cqny
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                consumer.accept(obj);
                return null;
            }
        });
        this.b = eiid.a(new ejvr() { // from class: cqnz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                consumer2.accept((Throwable) obj);
                return null;
            }
        });
    }
}
