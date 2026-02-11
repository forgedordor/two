package defpackage;

import android.graphics.Bitmap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rqq {
    public final rii a;
    public final rig b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rqq(rii riiVar, rig rigVar) {
        this.a = riiVar;
        this.b = rigVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Bitmap bitmap) {
        this.a.d(bitmap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(byte[] bArr) {
        rig rigVar = this.b;
        if (rigVar == null) {
            return;
        }
        rigVar.c(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] c(int i) {
        rig rigVar = this.b;
        return rigVar == null ? new byte[i] : (byte[]) rigVar.a(i, byte[].class);
    }
}
