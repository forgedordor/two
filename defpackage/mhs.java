package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mhs {
    public Uri a;
    public int b;
    public byte[] c;
    public Map d;
    public long e;
    public int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mhs(mht mhtVar) {
        this.a = mhtVar.a;
        this.b = mhtVar.b;
        this.c = mhtVar.c;
        this.d = mhtVar.d;
        this.e = mhtVar.e;
        this.f = mhtVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final mht a() {
        mee.h(this.a, "The uri must be set.");
        return new mht(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        this.a = Uri.parse(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public mhs() {
        this.b = 1;
        this.d = Collections.EMPTY_MAP;
    }
}
