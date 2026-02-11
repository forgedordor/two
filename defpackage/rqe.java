package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rqe implements rez {
    private final rqf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rqe(rqf rqfVar) {
        this.a = rqfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rez
    public final /* bridge */ /* synthetic */ rhy a(Object obj, int i, int i2, rex rexVar) {
        return rqf.a(ImageDecoder.createSource(ruu.a((InputStream) obj)), i, i2, rexVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rez
    public final /* bridge */ /* synthetic */ boolean b(Object obj, rex rexVar) {
        rqf rqfVar = this.a;
        rig rigVar = rqfVar.b;
        return rqf.b(rer.d(rqfVar.a, (InputStream) obj, rigVar));
    }
}
