package defpackage;

import android.util.Log;

/* compiled from: PG */
/* loaded from: classes.dex */
final class mfd implements mfe {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mfe
    public final void a(String str, String str2, Throwable th) {
        Log.d(str, mff.a(str2, th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mfe
    public final void b(String str, String str2, Throwable th) {
        Log.e(str, mff.a(str2, th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mfe
    public final void c(String str, String str2, Throwable th) {
        Log.w(str, mff.a(str2, th));
    }
}
