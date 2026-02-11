package defpackage;

import android.util.Size;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bcq extends bab {
    public final int b;
    public final int c;
    private final bbh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bcq(bbm bbmVar, Size size, bbh bbhVar) {
        super(bbmVar);
        if (size == null) {
            this.b = super.c();
            this.c = super.b();
        } else {
            this.b = size.getWidth();
            this.c = size.getHeight();
        }
        this.d = bbhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bab, defpackage.bbm
    public final int b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bab, defpackage.bbm
    public final int c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bab, defpackage.bbm
    public final bbh e() {
        return this.d;
    }
}
