package defpackage;

import android.graphics.Typeface;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kap extends kyw {
    final /* synthetic */ fdis a;
    final /* synthetic */ kcn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kap(fdis fdisVar, kcn kcnVar) {
        this.a = fdisVar;
        this.b = kcnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kyw
    public final void a(int i) {
        this.a.h(new IllegalStateException("Unable to load font " + this.b + " (reason=" + i + ')'));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kyw
    public final void b(Typeface typeface) {
        this.a.w(typeface);
    }
}
