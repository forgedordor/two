package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edvo {
    public final Context a;
    private final fctc c = fctd.a(new fdae() { // from class: edvl
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return Boolean.valueOf(fbjv.a.a().a(this.a.a));
        }
    });
    private final fctc d = fctd.a(new fdae() { // from class: edvm
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return Boolean.valueOf(fbjv.a.a().b(this.a.a));
        }
    });
    public final fctc b = fctd.a(new fdae() { // from class: edvn
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return Boolean.valueOf(fbjv.a.a().c(this.a.a));
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edvo(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return ((Boolean) this.c.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return ((Boolean) this.d.a()).booleanValue();
    }
}
