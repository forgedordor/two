package defpackage;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rno implements rfa {
    private final rii a;
    private final rfa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rno(rii riiVar, rfa rfaVar) {
        this.a = riiVar;
        this.b = rfaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.red
    public final /* bridge */ /* synthetic */ boolean a(Object obj, File file, rex rexVar) {
        return this.b.a(new rnr(((BitmapDrawable) ((rhy) obj).c()).getBitmap(), this.a), file, rexVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfa
    public final int b() {
        return 2;
    }
}
