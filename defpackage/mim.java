package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mim implements mhl {
    public long a;
    private final mhl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mim(mhl mhlVar) {
        this.b = mhlVar;
        Map map = Collections.EMPTY_MAP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mah
    public final int a(byte[] bArr, int i, int i2) {
        int iA = this.b.a(bArr, i, i2);
        if (iA != -1) {
            this.a += iA;
        }
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final long b(mht mhtVar) {
        Uri uri = mhtVar.a;
        Map map = Collections.EMPTY_MAP;
        try {
            return this.b.b(mhtVar);
        } finally {
            c();
            e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final Uri c() {
        return this.b.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final void d() {
        this.b.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final Map e() {
        return this.b.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final void f(min minVar) {
        mee.f(minVar);
        this.b.f(minVar);
    }
}
